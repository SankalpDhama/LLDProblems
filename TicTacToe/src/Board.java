public class Board {
    private final String[][] matrix;

    Board(int n) {
        this.matrix = new String[n][n];
    }

    void add(int i, int j, String symbol) {
        matrix[i][j] = symbol;
    }

    int getSize() {
        return matrix.length;
    }
    boolean isFree(int x,int y){
        if(x>=getSize() || y>=getSize()){
            return false;
        }
        return matrix[x][y]==null;
    }

    String get(int i, int j) {
        return matrix[i][j];
    }
}
