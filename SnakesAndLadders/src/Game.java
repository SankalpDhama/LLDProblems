import java.util.Deque;
import java.util.LinkedList;
import java.util.Random;

public class Game {
    private final Dice dice;
    Random rand;
    Deque<Player> turn;
    private final Board board;
    int totalCells;
    Game(int dices,int n,int players){
        rand=new Random();
        board=new Board();
        this.dice=new Dice(dices);
        this.totalCells=n*n;
        turn=new LinkedList<>();
        while(players-->0){
            turn.offerFirst(new Player(String.valueOf(players)));
        }
    }
    public void initializeGame(int snakes,int ladders){
        while(snakes-->0){
            int s=rand.nextInt(1,totalCells+1);
            int e=rand.nextInt(1,totalCells+1);
            if(e>s){
                int temp=s;
                s=e;
                e=temp;
            }
            board.addJump(s,s,e);
        }
        while(ladders-->0){
            int s=rand.nextInt(1,totalCells+1);
            int e=rand.nextInt(1,totalCells+1);
            if(s>e){
                int temp=s;
                s=e;
                e=temp;
            }
            board.addJump(s,s,e);
        }
    }
    public String startGame(){
        while(true){
            Player p=turn.pollFirst();
            turn.offerLast(p);
            int diceNum=this.dice.roll();
            p.position+=diceNum;
            if(board.hasPos(p.position)){
                Jump j=board.getPos(p.position);
                System.out.println((j.getStart()>j.getEnd()?"Bitten By Snake ":"Climbed the Ladder ")+j.getStart()+" -> "+j.getEnd());
                p.position=j.getEnd();
            }
            System.out.println("This is the Dice Rolled Number "+diceNum+" this is the position of player "+p.getId()+" "+p.position);
            if(p.position>=totalCells){
                System.out.println("Congratulations "+p.getId()+" is the winner");
                return p.getId();
            }
        }
    }

}
