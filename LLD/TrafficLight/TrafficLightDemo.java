interface TrafficLightState {
    void action(TrafficLight signal);
}

class RedState implements TrafficLightState {
    @Override
    public void action(TrafficLight signal) {
        signal.setState(new GreenState()); // next state
        System.out.println("Signal changed from RED to GREEN");
    }
}

class GreenState implements TrafficLightState {
    @Override
    public void action(TrafficLight signal) {
        signal.setState(new YellowState()); // next state
        System.out.println("Signal changed from GREEN to YELLOW");
    }
}

class YellowState implements TrafficLightState {
    @Override
    public void action(TrafficLight signal) {
        signal.setState(new RedState()); // next state
        System.out.println("Signal changed from YELLOW to RED");
    }
}

class TrafficLight {
    private TrafficLightState state;

    public TrafficLight () {
        this.state = new RedState(); // initial state
        System.out.println("Current Signal : RED");
    }

    public void setState(TrafficLightState state) {
        this.state = state;
    }

    public void change() {
        state.action(this);
    }
}

public class TrafficLightDemo {
    public static void main(String[] args) {
        TrafficLight signal = new TrafficLight();

        signal.change(); // RED -> GREEN
        signal.change(); // GREEN -> YELLOW
        signal.change(); // YELLOW -> RED
    }
}