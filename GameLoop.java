import java.util.ArrayList;
import java.util.Scanner;

public class GameLoop {
    public static void main(String[] args) {

        // white is true, black is false
        boolean curTeam = true;

        Board board = new Board();
        Scanner s = new Scanner(System.in);
        board.setBoard();
        while (!board.hasWon(true) && !board.hasWon(false)) {
            board.printBoard();
            ArrayList<Integer> moveInfo = getMoveInfo();
            while (!board.move(moveInfo.get(0), moveInfo.get(1), moveInfo.get(2), moveInfo.get(3), curTeam)) {
                System.out.println("Invalid move, try again.");
                board.printBoard();
                moveInfo = getMoveInfo();
            }
            board.promote();
            curTeam = !curTeam;
        }
    }
    public static ArrayList<Integer> getMoveInfo() {
        ArrayList<Integer> output = new ArrayList<>();
        Scanner s = new Scanner(System.in);
        System.out.print("Input row of piece to move: ");
        output.add(s.nextInt());
        System.out.print("Input column of piece to move: ");
        output.add(s.nextInt());
        System.out.print("Input row of space to move to: ");
        output.add(s.nextInt());
        System.out.print("Input column of space to move to: ");
        output.add(s.nextInt());
        return output;
    }

}
