import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        System.out.println("A B C  | Sum Carry");
        TruthTable.print(new int[3], 0);

        System.out.println("\nCalculator (from input.txt)");
        try {
            for (String line : Files.readAllLines(Path.of("input.txt"))) {
                runLine(line.trim());
            }
        } catch (IOException e) {
            System.out.println("Could not read input.txt");
        }

        System.out.println("\nCounter");
        Counter counter = new Counter();
        for (int i = 0; i < 5; i++) {
            counter.tick();
            System.out.println(counter.getValue());
        }

        System.out.println("\nTraffic light");
        TrafficLight light = new TrafficLight();
        for (int i = 0; i < 4; i++) {
            System.out.println(light.getState());
            light.tick();
        }
    }

    // A line looks like: ADD 5 3
    static void runLine(String line) {
        if (line.isEmpty()) return;
        try {
            String[] p = line.split("\\s+");
            if (p.length != 3) throw new IllegalArgumentException("Need 3 parts");
            int result = ALU.run(p[0], Integer.parseInt(p[1]), Integer.parseInt(p[2]));
            System.out.println(line + " = " + result);
        } catch (IllegalArgumentException e) {
            System.out.println("Bad line '" + line + "': " + e.getMessage());
        }
    }
}
