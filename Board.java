public class Board {
    private int size;
    private char[][] board;

    public Board(int n) {
        this.size = n;
        board = new char[n][n];
        reset();
    }

    public int getSize() {
        return size;//return size of board
    }

    public char[][] getBoard() {
        return board; //return game board
    }

    public boolean isValid(int r, int c) {
        return r >= 0 && r < size && c >= 0 && c < size; //it checks indices is valid or not
    }

    public boolean isEmpty(int r, int c) {
        return board[r][c] == ' ';//it checks any empty cell
    }

    public void setMove(int r, int c, char symbol) {
        board[r][c] = symbol;//it adds symbol to board;
    }

    public boolean checkRow(int r, char ch) {
        for (int i = 0; i < size; i++) {
            if (board[r][i] != ch) 
            return false;
        }
        return true;
    }

    public boolean checkCol(int c, char ch) {
        for (int i = 0; i < size; i++) {
            if (board[i][c] != ch) 
            return false;
        }
        return true;
    }

    public boolean checkDiag(char ch) {
        boolean mainDiag = true, antiDiag = true;
        for (int i = 0; i < size; i++) {
            if (board[i][i] != ch) mainDiag = false;
            if (board[i][size - 1 - i] != ch) antiDiag = false;
        }
        return mainDiag || antiDiag;
    }

    public boolean checkWin(int r, int c, char ch) {
        return checkRow(r, ch) || checkCol(c, ch) || checkDiag(ch);
    }

    public boolean isFull() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j] == ' ') 
                    return false;
            }
        }
        return true;
    }

    public void reset() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                board[i][j] = ' ';
            }
        }
    }
}
