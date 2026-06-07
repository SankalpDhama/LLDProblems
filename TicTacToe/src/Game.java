import java.util.*;

public class Game {
    private final Board board;
    private final Deque<Player> turn;
    private final Scanner sc;
    List<WinningStrategy> strategies;
    Game(int n) {
        board = new Board(n);
        sc=new Scanner(System.in);
        this.turn = new ArrayDeque<>();
    }

    void initializeGame(List<WinningStrategy> strategies) {
        this.strategies=strategies;
        System.out.println("Enter Number of Player");
        int players=sc.nextInt();
        for(int i=0;i<players;i++){
            System.out.println("Enter player Name");
            String name=sc.next();
            System.out.println("Enter player Symbol");
            String symbol=sc.next();
            turn.offerLast(new Player(name,symbol));
        }
    }

    void startGame() {
        while (true) {
            Player cur = turn.pollFirst();
            assert cur != null;
            System.out.println("Enter the row");
            int x=sc.nextInt();
            System.out.println("Enter the column");
            int y=sc.nextInt();
            System.out.println();
            if(!board.isFree(x,y)) {
                System.out.println("Invalid Move");
                turn.offerFirst(cur);
                continue;
            }
            board.add(x,y,cur.getSymbol());
            this.show();
            for(WinningStrategy strategy:strategies){
                if(strategy.isWin(this.board,cur.getSymbol(),x,y)){
                    System.out.println("Player "+cur.getName()+" wins");
                    return;
                }
            }
            if(isDraw()){
                System.out.println("Game is Draw");
                return;
            }
            turn.offerLast(cur);
        }
    }
    boolean isDraw(){
        int len=board.getSize();
        for(int i=0;i<len;i++){
            for(int j=0;j<len;j++){
                if(board.isFree(i,j)){
                    return false;
                }
            }
        }
        return true;
    }
    void show(){
        int len=board.getSize();
        for(int i=0;i<len;i++){
            for(int j=0;j<len;j++){
                System.out.print(" ");
                if(board.get(i,j)==null){
                    System.out.print("-");
                }else{
                    System.out.print(board.get(i,j));
                }
                System.out.print(" ");
            }
            System.out.println();
        }
    }
}
