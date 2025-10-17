import java.util.Scanner;

public class Play {
    private Scanner sc = new Scanner(System.in);
    private Board board;

    public Play(int size) {
        board = new Board(size);
    }

    public void start() {
        System.out.print("Enter Player 1 Name: ");
        String p1 = sc.next();
        System.out.print("Enter Player 2 Name: ");
        String p2 = sc.next();

        boolean turnP1 = true;
        int movesP1 = 0, movesP2 = 0;

        System.out.println("\n" + p1 + " (X) vs " + p2 + " (O)\n");
        PrintBoard.display(board);

        while (true) {
            String currentPlayer = turnP1 ? p1 : p2;
            char symbol = turnP1 ? 'X' : 'O';

            System.out.println("\n" + currentPlayer + "'s turn (" + symbol + ")");
            System.out.print("Enter row and column: ");
            int r = sc.nextInt(), c = sc.nextInt();

            while (!board.isValid(r, c)) {
                System.out.println("Invalid position! Try again.");
                System.out.print("Enter row and column: ");
                r = sc.nextInt(); c = sc.nextInt();
            }
            while (!board.isEmpty(r, c)) {
                System.out.println("Position already filled! Try another.");
                System.out.print("Enter row and column: ");
                r = sc.nextInt(); c = sc.nextInt();
            }

            board.setMove(r, c, symbol);
            PrintBoard.display(board);

            if (turnP1) movesP1++; else movesP2++;

            if ((turnP1 && movesP1 >= board.getSize()) || (!turnP1 && movesP2 >= board.getSize())) {
                if (board.checkWin(r, c, symbol)) {
                    System.out.println("\n Congratulations " + currentPlayer + "! You won the match!");
                    replayPrompt(p1, p2);
                    break;
                }
            }

            if (board.isFull()) {
                System.out.println("\n It's a Tie!");
                replayPrompt(p1, p2);
                break;
            }

            turnP1 = !turnP1;
        }
    }

    private void replayPrompt(String p1, String p2) {
        System.out.print("Do you want to play again? (1 = Yes / 0 = No): ");
        int choice = sc.nextInt();
        if (choice == 1) {
            board.reset();
            System.out.println("\n Restarting Game...\n");
            PrintBoard.display(board);
            start(); // restart the game
        } else {
            System.out.println("\n Thanks for playing! Goodbye!");
        }
    }
}
