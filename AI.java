import java.util.ArrayList;
class AI {
    private int maxDepth = 6;
    private int AIColor = -1;

    public AI(){}

    /**gets the AI's color
     * @return the AI's color
     */
    public int getAIColor(){
        return AIColor;
    }
    
    /**Gets the best move in a position for the AI
     * @param b the board to get the best position for
     * @param example ai.getBestMove(b)
     * @param return the best move for the AI
     */
    Coordinate getBestMove(Board b){
        int bestScore = Integer.MIN_VALUE;
        Coordinate bestMove = null;

        for(Coordinate move: b.getValidMoves(AIColor)){
            Board copy = new Board(b);
            copy.move(move, AIColor);
            int score = minimax(copy, maxDepth - 1, false, Integer.MIN_VALUE, Integer.MAX_VALUE);
            if(score > bestScore){
                bestScore = score;
                bestMove = move;
            }
        }
        return bestMove;
    }

    /**evaluates a move for the AI using the minimax algorithm with alpha beta pruning
     * @param b the board to evaluate on
     * @param depth how deep to analyze the position
     * @param isAIturn if its the AI's turn
     * @param alpha best guarenteed score for the AI
     * @param beta best guarenteed score for the Human
     * @param example minimax(b, 6, true, Integer.MIN_VALUE, Integer.MAX_VALUE)
     * @return the evaluation for a move
     */
    int minimax(Board b, int depth, boolean isAIturn, int alpha, int beta){
        System.out.println("Entered depth at" + depth);
        if(depth == 0){
            return b.evaluateBoard(AIColor);
        }

        int currentPlayer;
        if(isAIturn){
            currentPlayer = AIColor;
        }
        else{
            currentPlayer = -AIColor;
        }
        ArrayList<Coordinate> validMoves = b.getValidMoves(currentPlayer);
        if(validMoves.isEmpty()){
            return b.evaluateBoard(AIColor);
        }

        if(isAIturn){
            int max = Integer.MIN_VALUE;
            for(Coordinate move: validMoves){
                Board copy = new Board(b);
                copy.move(move, currentPlayer);
                int eval = minimax(copy, depth - 1, false, alpha, beta);
                max = Math.max(eval, max);
                alpha = Math.max(alpha, eval);
                if(beta <= alpha){
                    break;
                }
            }
            return max;
        }
        else{
            int min = Integer.MAX_VALUE;
            for(Coordinate move: validMoves){
                Board copy = new Board(b);
                copy.move(move, currentPlayer);
                int eval = minimax(copy, depth-1, true, alpha, beta);
                min = Math.min(min, eval);
                beta = Math.min(min, beta);
                if(beta <= alpha){
                    break;
                }
            }
            return min;
        }
    }
}
