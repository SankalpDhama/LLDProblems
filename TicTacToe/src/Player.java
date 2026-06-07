public class Player {
    private final String name;
    private final String symbol;
    Player(String id,String symbol){
        this.name=id;
        this.symbol=symbol;
    }
    String getName(){
        return this.name;
    }
    String getSymbol(){
        return this.symbol;
    }
}
