import java.util.Scanner;

class TicTacToe {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        char[][] board = {
            {'1', '2', '3'},
            {'4', '5', '6'},
            {'7', '8', '9'}
        };
        char player = 'X';
        int moves = 0;
        while (moves < 9) {
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    System.out.print(board[i][j] + " ");
                }
                System.out.println();
            }
            System.out.println("Player " + player + ", enter position:");
            int pos = sc.nextInt();
            int row = (pos - 1) / 3;
            int col = (pos - 1) % 3;
            if (pos < 1 || pos > 9 || board[row][col] == 'X' || board[row][col] == 'O') {
                System.out.println("Invalid position! Try again.");
                continue;
            }
            board[row][col] = player;
            moves++;
            boolean win = false;
            for (int i = 0; i < 3; i++) {
                if (board[i][0] == player &&
                    board[i][1] == player &&
                    board[i][2] == player) {
                    win = true;
                }
                if (board[0][i] == player &&
                    board[1][i] == player &&
                    board[2][i] == player) {
                    win = true;
                }
            }
            if (board[0][0] == player &&
                board[1][1] == player &&
                board[2][2] == player) {
                win = true;
            }
            if (board[0][2] == player &&
                board[1][1] == player &&
                board[2][0] == player) {
                win = true;
            }
            if (win) {
                System.out.println("Player " + player + " wins!");
                break;
            }
            if (player == 'X') {
                player = 'O';
            } else {
                player = 'X';
            }
        }
        if (moves == 9) {
            System.out.println("Match Draw!");
        }
        }
    }
}
    
 