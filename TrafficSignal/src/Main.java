
public class Main {
    public static void main(String[] args) {
        TrafficSignal signal = new TrafficSignal();
        int i = 100;
        while (i-- >= 0) {
            signal.show();
            signal.change();
        }
    }
}

class TrafficSignal {
    TrafficState state;

    TrafficSignal() {
        state = new RedState();
    }

    public void change() {
        state.changeState(this);
    }

    public void setState(TrafficState state) {
        this.state = state;
    }

    public void show() {
        this.state.showColor();
    }
}

interface TrafficState {
    void showColor();

    void changeState(TrafficSignal signal);
}

class RedState implements TrafficState {
    public void showColor() {
        System.out.println("Red Color");
    }

    public void changeState(TrafficSignal signal) {
        signal.setState(new GreenState());
    }
}

class YellowState implements TrafficState {
    public void showColor() {
        System.out.println("Yellow Color");
    }

    public void changeState(TrafficSignal signal) {
        signal.setState(new RedState());
    }
}


class GreenState implements TrafficState {
    public void showColor() {
        System.out.println("Green Color");
    }

    public void changeState(TrafficSignal signal) {
        signal.setState(new YellowState());
    }
}