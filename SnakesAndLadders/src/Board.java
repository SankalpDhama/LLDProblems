import java.util.HashMap;
import java.util.Map;

public class Board {
    private final Map<Integer,Jump> map;
    Board(){
        this.map=new HashMap<>();
    }
    public boolean hasPos(int pos){
        return map.containsKey(pos);
    }
    public Jump getPos(int pos){
        return map.get(pos);
    }
    public void addJump(int pos,int s,int e){
        map.put(pos,new Jump(s,e));
    }
}
