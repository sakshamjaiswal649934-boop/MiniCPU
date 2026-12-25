// A state machine: RED -> GREEN -> YELLOW -> RED
public class TrafficLight {
    private String state = "RED";

    void tick() {
        if (state.equals("RED")) state = "GREEN";
        else if (state.equals("GREEN")) state = "YELLOW";
        else state = "RED";
    }

    String getState() { return state; }
}
