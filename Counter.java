// Memory: remembers a number and adds 1 on every clock tick.
public class Counter {
    private int value = 0;

    void tick() { value = Adder.add4(value, 1, 0); }   // after 15 comes 0

    int getValue() { return value; }
}
