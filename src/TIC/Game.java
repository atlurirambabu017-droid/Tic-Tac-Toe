package TIC;

import java.util.Scanner;
public class Game {


    static char[][] board = new char[3][3];

    static char currentPlayer = 'X';

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        initializeBoard();

        System.out.println("===== TIC TAC TOE GAME =====");

        while (true) {

            displayBoard();

            System.out.println(
                "Player " + currentPlayer + " turn"
            );

            System.out.print(
                "Enter position (1-9): "
            );

            int position = sc.nextInt();

            if (position < 1 || position > 9) {
                System.out.println("Invalid position!");
                continue;
            }

            int row = (position - 1) / 3;
            int col = (position - 1) % 3;

            if (board[row][col] != ' ') {

                System.out.println("Position already occupied!");
                continue;
            }

            board[row][col] = currentPlayer;

            if (checkWinner()) {

                displayBoard();

                System.out.println(
                    "Congratulations! Player "
                    + currentPlayer + " Wins!"
                );

                break;
            }

            if (isDraw()) {

                displayBoard();

                System.out.println("Game Draw!");

                break;
            }

            currentPlayer =
                (currentPlayer == 'X') ? 'O' : 'X';
        }

        sc.close();
    }

    
    static void initializeBoard() {

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                board[i][j] = ' ';

            }
        }
    }

    static void displayBoard() {

        System.out.println();

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print(" " + board[i][j] + " ");

                if (j < 2) {
                    System.out.print("|");
                }
            }

            System.out.println();

            if (i < 2) {
                System.out.println("-----------");
            }
        }

        System.out.println();
    }

    static boolean checkWinner() {

        for (int i = 0; i < 3; i++) {

            if (board[i][0] != ' ' &&
                board[i][0] == board[i][1] &&
                board[i][1] == board[i][2]) {

                return true;
            }

            // Check columns
            if (board[0][i] != ' ' &&
                board[0][i] == board[1][i] &&
                board[1][i] == board[2][i]) {

                return true;
            }
        }

        if (board[0][0] != ' ' &&
            board[0][0] == board[1][1] &&
            board[1][1] == board[2][2]) {

            return true;
        }

        if (board[0][2] != ' ' &&
            board[0][2] == board[1][1] &&
            board[1][1] == board[2][0]) {

            return true;
        }

        return false;
    }

    static boolean isDraw() {

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                if (board[i][j] == ' ') {

                    return false;
                }
            }
        }

        return true;
    }
}


