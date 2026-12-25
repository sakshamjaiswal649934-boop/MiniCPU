// Checks every possible pair of 4-bit numbers.
public class Test {
    public static void main(String[] args) {
        int failed = 0;
        for (int a = 0; a < 16; a++) {
            for (int b = 0; b < 16; b++) {
                if (ALU.run("ADD", a, b) != (a + b) % 16) failed++;
                if (ALU.run("SUB", a, b) != (a - b + 16) % 16) failed++;
                if (ALU.run("AND", a, b) != (a & b)) failed++;
                if (ALU.run("OR", a, b) != (a | b)) failed++;
            }
        }
        System.out.println(failed == 0 ? "All tests passed" : failed + " tests failed");
    }
}
