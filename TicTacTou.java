class TicTacTou {

    char[][] board = new char[3][3];

    public TicTacTou() {
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
    }

    public void printBoard() {

        for(int i = 0; i < 3; i++) {

            for(int j = 0; j < 3; j++) {

                System.out.print(board[i][j]);

                if(j < 2) {
                    System.out.print(" | ");
                }
            }

            System.out.println();

            if(i < 2) {
                System.out.println("---------");
            }
        }

    }
    public static void main(String[] args) {
    TicTacTou game = new TicTacTou();
    game.printBoard();
}
}