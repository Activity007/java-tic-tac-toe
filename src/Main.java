import java.util.Scanner;

public class Main {
    static String[][] board = {
            {"-", "-", "-"},
            {"-", "-", "-"},
            {"-", "-", "-",}
    };
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) throws Exception {
        String welcome = "Welcome to tic tac toe Game version 2.0";
        for (byte ch : welcome.getBytes()) {
            Thread.sleep(50);
            System.out.print((char) ch);
        }
        boolean playAgain = true;
        while (playAgain) {
            playGame();
            System.out.print("Do you want to play again? (y/n): ");
            String response = scanner.nextLine().trim().toLowerCase();
            playAgain = response.equals("y") || response.equals("yes");
            if (playAgain) {
                resetBoard();
            }
        }
        System.out.println("Thanks for playing!");
        scanner.close();
    }
    public static void playGame() throws Exception {
        printBoard();
        System.out.println("This game contains two players A & B");
        String currentPlayer = "X";
        int moves = 0;
        while (moves < 9) {
            System.out.println("[+] Player " + (currentPlayer.equals("X") ? "A" : "B") + " (" + currentPlayer + "): ");
            int r, c;
            boolean validMove = false;
            while (!validMove) {
                System.out.print("[+] Insert row number : ");
                r = scanner.nextInt();
                System.out.print("[+] Insert column number : ");
                c = scanner.nextInt();
                scanner.nextLine();
                if (r < 1 || r > 3 || c < 1 || c > 3) {
                    System.out.println("Invalid input! Please enter numbers between 1 and 3.");
                } else if (!board[r - 1][c - 1].equals("-")) {
                    System.out.println("Cell already taken! Choose another cell.");
                } else {
                    board[r - 1][c - 1] = currentPlayer;
                    validMove = true;
                }
            }
            printBoard();
            moves++;
            if (checkWinner(currentPlayer)) {
                System.out.println("===== Player " + (currentPlayer.equals("X") ? "A" : "B") + " (" + currentPlayer + ") WINS! =====");
                return;
            }
            currentPlayer = currentPlayer.equals("X") ? "O" : "X";
        }

        System.out.println("It's a DRAW!");
    }
    public static void printBoard() throws Exception {
        System.out.println();
        for (String[] row : board) {
            for (String col : row) {
                Thread.sleep(100);
                System.out.print(col + " | ");
            }
            System.out.println();
        }
    }
    public static boolean checkWinner(String player) {
        // Check rows
        for (int i = 0; i < 3; i++) {
            if (board[i][0].equals(player) && board[i][1].equals(player) && board[i][2].equals(player)) {
                return true;
            }
        }
        // Check columns
        for (int i = 0; i < 3; i++) {
            if (board[0][i].equals(player) && board[1][i].equals(player) && board[2][i].equals(player)) {
                return true;
            }
        }
        // Check diagonals
        if (board[0][0].equals(player) && board[1][1].equals(player) && board[2][2].equals(player)) {
            return true;
        }
        if (board[0][2].equals(player) && board[1][1].equals(player) && board[2][0].equals(player)) {
            return true;
        }
        return false;
    }
    public static void resetBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = "-";
            }
        }
        System.out.println("Board has been reset!");
    }
}