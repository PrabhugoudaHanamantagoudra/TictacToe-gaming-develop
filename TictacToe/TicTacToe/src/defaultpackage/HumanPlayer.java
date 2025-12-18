package defaultpackage;

import java.util.Scanner;

class HumanPlayer extends Player {

    static Scanner scan = new Scanner(System.in);

    HumanPlayer(String name, char mark) {
        super(name, mark);
    }

    @Override
    void makeMove() {
        int row;
        int col;
        do {
            System.out.println("Enter row and col");
            row = scan.nextInt();
            col = scan.nextInt();
        } while (TicTacToe.board[row][col] != ' ');

        TicTacToe.placeMark(row, col, mark);
    }
}
