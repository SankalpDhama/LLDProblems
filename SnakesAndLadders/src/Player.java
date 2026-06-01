public class Player {
    int position;
    private final String id;

    Player(String id){
        this.id=id;
        this.position=0;
    }
    public String getId(){
        return this.id;
    }
}
