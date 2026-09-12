import java.util.Scanner;

class TicTacToe {

    char[][] board = new char[3][3];
    char currentPlayer;

    void initializeBoard() {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                board[i][j] = ' ';
            }
        }
    }

    void displayBoard() {
        for (int i = 0; i < board.length; i++) {

            for (int j = 0; j < board[i].length; j++) {
                System.out.print(board[i][j]);

                if (j < board[i].length - 1) {
                    System.out.print(" | ");
                }
            }

            System.out.println();

            if (i < board.length - 1) {
                System.out.println("---------");
            }
        }
    }

    boolean checkWinner() {

        // Check rows
        for (int i = 0; i < board.length; i++) {
            if (board[i][0] == currentPlayer &&
                board[i][1] == currentPlayer &&
                board[i][2] == currentPlayer) {
                return true;
            }
        }

        // Check columns
        for (int j = 0; j < board[0].length; j++) {
            if (board[0][j] == currentPlayer &&
                board[1][j] == currentPlayer &&
                board[2][j] == currentPlayer) {
                return true;
            }
        }

        // Check first diagonal
        if (board[0][0] == currentPlayer &&
            board[1][1] == currentPlayer &&
            board[2][2] == currentPlayer) {
            return true;
        }

        // Check second diagonal
        if (board[0][2] == currentPlayer &&
            board[1][1] == currentPlayer &&
            board[2][0] == currentPlayer) {
            return true;
        }

        return false;
    }

    boolean checkDraw() {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {

                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TicTacToe game = new TicTacToe();

        game.initializeBoard();

        System.out.print("Player 1, choose X or O: ");
        char player1 = sc.next().charAt(0);

        char player2;

        if (player1 == 'X') {
            player2 = 'O';
        } else {
            player2 = 'X';
        }

        // X always starts
        if (player1 == 'X') {
            game.currentPlayer = player1;
        } else {
            game.currentPlayer = player2;
        }

        boolean gameOver = false;

        while (!gameOver) {

            game.displayBoard();

            System.out.println("Player " + game.currentPlayer + ", enter row and column:");

            int row = sc.nextInt();
            int col = sc.nextInt();

            // Check valid position
            if (row >= 0 && row < game.board.length &&
                col >= 0 && col < game.board[row].length) {

                // Check if cell is empty
                if (game.board[row][col] == ' ') {

                    game.board[row][col] = game.currentPlayer;

                    if (game.checkWinner()) {
                        game.displayBoard();
                        System.out.println("Player " + game.currentPlayer + " wins!");
                        gameOver = true;
                    }
                    else if (game.checkDraw()) {
                        game.displayBoard();
                        System.out.println("It's a draw!");
                        gameOver = true;
                    }
                    else {
                        // Switch player
                        if (game.currentPlayer == 'X') {
                            game.currentPlayer = 'O';
                        } else {
                            game.currentPlayer = 'X';
                        }
                    }

                } else {
                    System.out.println("This cell is occupied. Choose another cell.");
                }

            } else {
                System.out.println("Invalid row or column. Choose between 0 and 2.");
            }
        }

        sc.close();
    }
}