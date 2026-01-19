import java.util.Arrays;
import java.util.ArrayList;
public class Board {
    private int[][] board;
    private int currentPlayer;
    private int blackScore;
    private int whiteScore;
    private int[][] pieceSquaretable = {
        {100, -20, 10,  5,  5, 10, -20, 100},
        {-20, -50, -2, -2, -2, -2, -50, -20},
        {10,  -2,  0,  0,  0,  0,  -2,  10},
        {5,   -2,  0,  0,  0,  0,  -2,   5},
        {5,   -2,  0,  0,  0,  0,  -2,   5},
        {10,  -2,  0,  0,  0,  0,  -2,  10},
        {-20, -50, -2, -2, -2, -2, -50, -20},
        {100, -20, 10,  5,  5, 10, -20, 100}
    };
    private Coordinate lastMove;
    private ArrayList<Coordinate> lastFlipped = new ArrayList<>();

    Board(){
        board = new int[8][8];
        //put white's pieces
        board[3][3] = -1;
        board[4][4] = -1;
        //put black's pieces
        board[3][4] = 1;
        board[4][3] = 1;
        //Black starts
        currentPlayer = 1;
        blackScore = 2;
        whiteScore = 2;
    }

    Board(Board other){
        board = new int[8][8];
        for(int i = 0; i < 8; i++){
            board[i] = other.board[i].clone();
        }
        this.currentPlayer = other.currentPlayer;
        this.whiteScore = other.whiteScore;
        this.blackScore = other.blackScore;
    }
    
    /**gets the last move on the board
     * @param example b.getLastMove()
     * @return the last move on the board
    */
    public Coordinate getLastMove(){
        return lastMove;
    }
    
    /**gets the list of all pieces that were flipped because of the last move
     * @param example b.getLastFlipped()
     * @return the list of all pieces that were flipped because of the last move
     */
    public ArrayList<Coordinate> getLastFlipped(){
        return lastFlipped;
    }

    /**Clears the last move info of the board
     * @param example b.clearLatMoveInfo()
     */
    public void clearLastMoveInfo(){
        lastMove = null;
        lastFlipped.clear();
    }
    
    /**gets the current player
     * @param example b.getCurrentPlayer()
     * @return current player
     */
    public int getCurrentPlayer(){
        return currentPlayer;
    }

    /**returns the score of a player
     * @param player the player whose score is needed
     * @param example b.getScore(-1)
     * @return the score of the specified player
     */
    public int getScore(int player){
        if(player == 1){
            return blackScore;
        }
        return whiteScore;
    }

    /**prints the board
     * @param b board object
     * @param example printBoard(b)
    */
    static void printBoard(Board b){
        for(int row = 0; row < 8; row++){
            System.out.println(Arrays.toString(b.board[row]));
        }
        System.out.println("\n\n");
    }
    
    /**gets the color of a piece at a certain place
     * @param c the coordinate of a piece
     * @param example b.getColor(Coordinate.fromString("F5"))
     * @return the color of the piece at the coordinate
     */
    public int getColor(Coordinate c){
        return board[c.getRow()][c.getCol()];
    }

    /**Checks if a coordinate is a valid move 
     * @param c the coordinate where the player wants to move
     * @param player the player whose turn it is
     * @param example b.isValidMove(Coordinate.fromString("C4"), 1)
     * @return if its a valid move 
     */
    boolean isValidMove(Coordinate c, int player){
        if(getColor(c) != 0){
            return false;
        }
        int[] dRow = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dCol = {-1, 0, 1, -1, 1, -1, 0, 1};

        for(int dir = 0; dir < 8; dir++){
            int rowCoordinate = c.getRow() + dRow[dir];
            int colCoordinate = c.getCol() + dCol[dir];
            boolean opponentPiece = false;
            while(rowCoordinate >= 0 && rowCoordinate < 8 && colCoordinate >= 0 && colCoordinate < 8){
                int color = board[rowCoordinate][colCoordinate];
                if(color == -player){
                    opponentPiece = true;
                }
                else if(color == player && opponentPiece){
                    return true;
                }
                else{
                    break;
                }
                rowCoordinate += dRow[dir];
                colCoordinate += dCol[dir];
            }
        }
        return false;
    }

    /**Returns all the valid moves of the current player
     * @param player the player to look for valid moves
     * @param example b.getValidMoves(1)
     */
    public ArrayList<Coordinate> getValidMoves(int player){
        ArrayList<Coordinate> validMoves = new ArrayList<>();
        for(int row = 0; row < 8; row ++){
            for(int col = 0; col < 8; col++){
                Coordinate c = new Coordinate(row, col);
                if(isValidMove(c, player)){
                    validMoves.add(c);
                }
            }
        }
        return validMoves;
    }

    /**checks if a player has valid moves
     * @param player the player to check for
     * @param example b.hasValidMoves(-1)
     * @return true if player has valid moves else false
     */
    boolean hasValidMoves(int player){
        return !getValidMoves(player).isEmpty();
    }

    /**makes the move at the coordinate the player says
     * @param coordinate the coordinate to move
     * @param player the player to move for
     */
    public void move(Coordinate c, int player) throws IllegalArgumentException{
        clearLastMoveInfo();
        if(!isValidMove(c, player)){
           throw new IllegalArgumentException("Invalid move, please choose another move");
        }
        lastMove = c;
        board[c.getRow()][c.getCol()] = player;
        if(player == 1){
            blackScore++;
        }
        else{
            whiteScore++;
        }

        int[] dRow = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dCol = {-1, 0, 1, -1, 1, -1, 0, 1};

        for(int dir = 0; dir < 8; dir++){
            int x = c.getRow() + dRow[dir];
            int y = c.getCol() + dCol[dir];
            ArrayList<Coordinate> toFlip = new ArrayList<>();
            while(x >= 0 && x < 8 && y < 8 && y >= 0){
                int color = board[x][y];
                if(color == -player){
                    toFlip.add(new Coordinate(x, y));
                    
                }
                else if(color == player){
                    for(Coordinate c2: toFlip){
                        board[c2.getRow()][c2.getCol()] = player;
                        lastFlipped.add(new Coordinate(c2.getRow(), c2.getCol()));
                        if(player == 1){
                            blackScore++;
                            whiteScore--;
                        }
                        else{
                            whiteScore++;
                            blackScore--;
                        }
                    }
                    break;
                }
                else{
                    break;
                }
                x += dRow[dir];
                y += dCol[dir];
            }
        }
        currentPlayer = -1 * currentPlayer;

    }

    /**returns how strong a square is based on our piece square table
     * @param the row of the move
     * @param col the column of the move
     * @param example b.evaluateSquare(5, 6)
     * @return the strength of the move
     */
    public int evaluateSquare(int row, int col){
        return pieceSquaretable[row][col];
    }
    
    /**Evaluates the current board from the perspective of a player
     * @param player the player to evaluate for
     * @param example b.evaluateBoard(1)
     * @return the evaluation of the board
     */
    public int evaluateBoard(int player){
        int material = 5 * (getScore(player) - getScore(-player));
        int numMoves = 10 * (getValidMoves(player).size() - getValidMoves(-player).size());
        int positionalScore = 0;
        for(int row = 0; row < 8; row++){
            for(int col = 0; col < 8; col ++){
                if(board[row][col] == player){
                    positionalScore += evaluateSquare(row, col);
                }
                else if(board[row][col] == -player){
                    positionalScore -= evaluateSquare(row, col);
                }
            }
        }
        return material + numMoves + positionalScore;

    }
    
}
