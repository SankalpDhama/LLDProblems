import java.util.Random;

public class Dice {
    Random rand;
    private final int num;

    Dice(int num) {
        this.num = num;
        rand = new Random();
    }

    public int roll() {
        return rand.nextInt(num, (num * 6)+1);
    }
}
