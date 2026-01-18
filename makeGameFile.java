import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;

public class makeGameFile {
    public static void main(String[] args) {
        Board b = new Board();
        int currentPlayer = 1;

        try{
            FileWriter writer = new FileWriter(new File("game.txt"));
            while(b.hasValidMoves(1) || b.hasValidMoves(-1)){
                ArrayList<Coordinate> moves = b.getValidMoves(currentPlayer);
                if(!moves.isEmpty()){
                    Coordinate move = moves.get(0);
                    b.move(move, currentPlayer);
                    writer.write(move.toString() + "\n");
                }
                currentPlayer *= -1;
                
            }
            writer.close();

        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

}
