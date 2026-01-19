import java.awt.*;
import javax.swing.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

class GUI extends JFrame{
    private Grid grid;
    public GUI(boolean isPVP){
        super("Othello");
        Board board = new Board();
        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(new Color(59, 59, 59));
        JLabel winnerLabel = new JLabel("Black's Turn");
        winnerLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        winnerLabel.setFont(new Font("Arial", Font.BOLD, 20));
        winnerLabel.setPreferredSize(new Dimension(0, 50));
        winnerLabel.setForeground(new Color(255, 255, 255));
        
        JPanel contentPanel = new JPanel(new BorderLayout());
        
        JPanel scorePanel = new JPanel();
        scorePanel.setLayout(new BoxLayout(scorePanel, BoxLayout.Y_AXIS));
        scorePanel.setPreferredSize(new Dimension(200, 0));
        scorePanel.setBackground(new Color(59, 59, 59));

        int blackScore = board.getScore(1);
        int whiteScore = board.getScore(-1);
        JLabel blackScoreLabel = new JLabel("Black: " + blackScore);
        JLabel whiteScoreLabel = new JLabel("White: " + whiteScore);

        blackScoreLabel.setFont(new Font("Arial", Font.BOLD, 20));
        blackScoreLabel.setForeground(new Color(255, 165, 0));
        whiteScoreLabel.setFont(new Font("Arial", Font.BOLD, 20));
        whiteScoreLabel.setForeground(new Color(255, 165, 0));

        scorePanel.add(blackScoreLabel);
        scorePanel.add(whiteScoreLabel);
        
        grid = new Grid(board, winnerLabel, blackScoreLabel, whiteScoreLabel, !isPVP);
        
        contentPanel.add(grid, BorderLayout.CENTER);
        contentPanel.add(scorePanel, BorderLayout.EAST);
 
        mainPanel.add(contentPanel);
        mainPanel.add(winnerLabel);
        add(mainPanel);

        pack();
        setSize(1000, 700);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
    public Grid getGrid(){
        return grid;
    }

    public static void main(String[] args){
        GUI gui = new GUI(true);
        gui.getGrid().performActionTest("TestOne.txt");

        /*
        GUI gui2 = new GUI(true);
        gui2.getGrid().performActionTest("TestThree.txt");
        */

        /*
        GUI gui3 = new GUI(true);
        gui2.getGrid().performActionTest("game.txt");
        */
    }
}

class Grid extends JPanel{
    AI ai = new AI();
    JButton[][] grid = new JButton[8][8];
    Board board;
    JLabel winnerLabel;
    ImageIcon blackPiece;
    ImageIcon whitePiece;
    ImageIcon validMoveCircleBlack;
    ImageIcon validMoveCircleWhite;
    int currentPlayer = 1;
    JLabel blackScoreLabel;
    JLabel whiteScoreLabel;
    boolean isPlayerVsComputer = false; 
    
    public Grid(Board board, JLabel winnerLabel, JLabel blackScoreLabel, JLabel whiteScoreLabel, boolean isPlayerVsComputer){
        super(new GridLayout(8,8, 0, 0));
        this.board = board;
        this.winnerLabel = winnerLabel;
        this.blackScoreLabel = blackScoreLabel;
        this.whiteScoreLabel = whiteScoreLabel;
        this.isPlayerVsComputer = isPlayerVsComputer;
        loadImages();
        initializeButtons();
        updateDisplay(); 
    }
    
    public void updateScoreDisplay(){
        blackScoreLabel.setText("Black: " + board.getScore(1));
        whiteScoreLabel.setText("White: " + board.getScore(-1));
    }
    
    public void loadImages(){

            ImageIcon blackIcon = new ImageIcon("black_circle.png");
            ImageIcon whiteIcon = new ImageIcon("white_circle.png");
            ImageIcon validMoveIconBlack = new ImageIcon("valid_move.png");
            ImageIcon validMoveIconWhite = new ImageIcon("validMoveCircleWhite.png");

            
            
            Image blackImg = blackIcon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
            Image whiteImg = whiteIcon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
            Image validMoveImgBlack = validMoveIconBlack.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH); 
            Image validMoveImgWhite = validMoveIconWhite.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH); 
            
            blackPiece = new ImageIcon(blackImg);
            whitePiece = new ImageIcon(whiteImg);
            validMoveCircleBlack = new ImageIcon(validMoveImgBlack);
            validMoveCircleWhite = new ImageIcon(validMoveImgWhite);
    }

    public void initializeButtons(){
        for(int i = 0; i < 8; i++){
            for(int j = 0; j < 8; j++){
                grid[i][j] = new JButton("");
                grid[i][j].setPreferredSize(new Dimension(60, 60));
                grid[i][j].setBackground(new Color(0, 140, 0));
                grid[i][j].setOpaque(true);
                grid[i][j].setBorderPainted(true);
                addActionListener(i, j);
                add(grid[i][j]);
            }
        }
    }
    

    
    // use getScore method from Board class to get the number of black/white chips and add a panel on the side displaying it
    // for each player use isValidMove to get list of moves and loop thorough to replace them with empty circles

    public void updateDisplay(){
        for(int row = 0; row < 8; row++){
            for (int col = 0; col < 8; col++){
                grid[row][col].setBackground(new Color(0, 140, 0));
            }
        }
        Coordinate lastMove = board.getLastMove();
        if(lastMove != null){
            grid[lastMove.getRow()][lastMove.getCol()].setBackground(new Color(230, 200, 60));
        }
        for(Coordinate c: board.getLastFlipped()){
            grid[c.getRow()][c.getCol()].setBackground(new Color(200, 100, 80));
        }
        
        for(int i = 0; i < 8; i++){
            for(int j = 0; j < 8; j++){
                Coordinate c = new Coordinate(i, j);
                int piece = board.getColor(c);
                
                if(piece == 1){
                    //Black piece
                    grid[i][j].setIcon(blackPiece);
                }else if(piece == -1){
                    //White piece
                    grid[i][j].setIcon(whitePiece);
                }else {
                //Empty square
                if(board.isValidMove(c, currentPlayer) && currentPlayer == 1){
                    grid[i][j].setIcon(validMoveCircleBlack);  
                }
                else if(board.isValidMove(c, currentPlayer) && currentPlayer == -1){
                    grid[i][j].setIcon(validMoveCircleWhite);
                }
                else {
                    grid[i][j].setIcon(null);  
                }
                }
            }
        }
    }

    public void addActionListener(int i, int j){
            grid[i][j].addActionListener(e -> performAction(i, j));
        }

    public void performAction(int i, int j){
        Coordinate coordinate = new Coordinate(i, j);
        
        try {
            board.clearLastMoveInfo();
            board.move(coordinate, currentPlayer);
            updateScoreDisplay();  
            updateDisplay();
            
            
            currentPlayer = currentPlayer * -1; 

            // if the player can't make a move then we have to pass it back to the other player
            if(!board.hasValidMoves(currentPlayer)){
                currentPlayer = currentPlayer * -1; 
            }
                        
            if(currentPlayer== 1){
                winnerLabel.setText("Black's Turn");
            }else{
                winnerLabel.setText("White's Turn");
            }

            boolean validMovesBlack = board.hasValidMoves(1);
            boolean validMovesWhite = board.hasValidMoves(-1);

            if(!validMovesBlack && !validMovesWhite){
                endGame();
                return;
            }
            
            updateDisplay();

            if(isPlayerVsComputer && currentPlayer == -1 && board.hasValidMoves(currentPlayer)){
                winnerLabel.setText("White's Turn");


                new javax.swing.Timer(100, e ->{

                    Coordinate aiMove = ai.getBestMove(board);
                    if(aiMove != null){
                        board.clearLastMoveInfo();
                        board.move(aiMove, currentPlayer);
                        updateScoreDisplay();
                        

                        currentPlayer = 1;
                        winnerLabel.setText("Black's Turn");

                        if(!board.hasValidMoves(currentPlayer)){
                            currentPlayer = -1;
                            winnerLabel.setText("White's Turn");
                        }


                        if(!board.hasValidMoves(1) && !board.hasValidMoves(-1)){
                            endGame();
                        }
                        updateDisplay();
                    }
                    ((javax.swing.Timer)e.getSource()).stop();

                    }).start();
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid Move");
        }
    }

    public void performActionTest(String filename) {
        try {
            Scanner reader = new Scanner(new File(filename));
            
            while(reader.hasNextLine()){
                String coordinate = reader.nextLine().trim();
            
                if(!coordinate.isEmpty()) {
                    Coordinate coordinate1 = Coordinate.fromString(coordinate);

                    try {
                        board.move(coordinate1, currentPlayer);
                        updateScoreDisplay();  
                        
                        currentPlayer = currentPlayer * -1; 

                        // if the player can't make a move then we have to pass it back to the other player
                        if(!board.hasValidMoves(currentPlayer)){
                            currentPlayer = currentPlayer * -1; 
                        }
                                    
                        if(currentPlayer== 1){
                            winnerLabel.setText("Black's Turn");
                        }else{
                            winnerLabel.setText("White's Turn");
                        }

                        boolean validMovesBlack = board.hasValidMoves(1);
                        boolean validMovesWhite = board.hasValidMoves(-1);

                        if(!validMovesBlack && !validMovesWhite){
                            endGame();
                        }
                        
                        updateDisplay();
                        
                    }catch(IllegalArgumentException e){
                        System.out.println("Invalid Move" );
                    }
                }
            }
            reader.close();
            
        }catch(FileNotFoundException e){
            System.out.println("File not found");
        }
    }

    public void endGame(){
        String winner = "";
        int blackChips = board.getScore(1);
        int whiteChips = board.getScore(-1);
    
        if(blackChips>whiteChips){
            winner = "BLACK WINS";
        }
        else if(whiteChips > blackChips){
            winner = "WHITE WINS";
        }
        else{
            winner = "TIE";
        }

        winnerLabel.setText(winner);
    }
}