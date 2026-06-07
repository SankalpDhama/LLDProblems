class Diagonal implements WinningStrategy {
    public boolean isWin(Board board, String symbol, int x, int y) {
        int len = board.getSize();
        boolean diagonal = true;
        boolean antidiagonal = true;
        for (int i = 0, j = 0; i < len && j < len; i++, j++) {
            if (board.get(i,j)==null || !board.get(i, j).equals(symbol)) {
                diagonal = false;
                break;
            }
        }
        for (int i = 0, j = len - 1; i < len && j >= 0; i++, j--) {
            if (board.get(i,j)==null ||  !board.get(i, j).equals(symbol)) {
                antidiagonal = false;
                break;
            }
        }
        return diagonal || antidiagonal;
    }
}


class Horizontal implements WinningStrategy {
    public boolean isWin(Board board, String symbol, int x, int y) {
        int len = board.getSize();
        for (int i = y; i < len; i++) {
            if (board.get(x,i)==null || !board.get(x, i).equals(symbol)) {
                return false;
            }
        }
        return true;
    }
}


class Vertical implements WinningStrategy {
    public boolean isWin(Board board, String symbol, int x, int y) {
        int len = board.getSize();
        for (int i = x; i < len; i++) {
            if (board.get(i,y)==null || !board.get(i, y).equals(symbol)) {
                return false;
            }
        }
        return true;
    }
}
