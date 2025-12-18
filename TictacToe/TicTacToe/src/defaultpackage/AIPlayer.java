package defaultpackage;

class AIPlayer extends Player {

    AIPlayer(String name, char mark) {
        super(name, mark);
    }

    @Override
    void makeMove() {
        int row, col;
        do {
            row = (int)(Math.random() * 3);
            col = (int)(Math.random() * 3);
        } while (TicTacToe.board[row][col] != ' ');

        System.out.println(name + " chose: " + row + " " + col);
        TicTacToe.placeMark(row, col, mark);
    }
}
