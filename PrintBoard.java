public class PrintBoard {
    public static void display(Board board) {
        char[][] grid = board.getBoard();
        int n = board.getSize();

        System.out.print("       ");
        for (int i = 0; i < n; i++) {
            System.out.print(i + "     ");
        }
        System.out.println();

        for (int i = 0; i < n; i++) {
            System.out.print("   +");
            for (int j = 0; j < n; j++) {
                System.out.print("-----+");
            }
            System.out.println();

            System.out.print(i + "  |");
            for (int j = 0; j < n; j++) {
                System.out.print("  " + grid[i][j] + "  |");
            }
            System.out.println();
        }

        System.out.print("   +");
        for (int j = 0; j < n; j++) {
            System.out.print("-----+");
        }
        System.out.println();
    }
}
