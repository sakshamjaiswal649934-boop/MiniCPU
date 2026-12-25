// A small calculator with 4 operations on 4-bit numbers.
public class ALU {
    static int run(String op, int a, int b) {
        check(a);
        check(b);
        switch (op) {
            case "ADD": return Adder.add4(a, b, 0);
            case "SUB": return Adder.add4(a, flip(b), 1);   // two's complement
            case "AND": return bitwise(a, b, true);
            case "OR":  return bitwise(a, b, false);
            default: throw new IllegalArgumentException("Unknown operation: " + op);
        }
    }

    static void check(int n) {
        if (n < 0 || n > 15) {
            throw new IllegalArgumentException("Number must be 0 to 15: " + n);
        }
    }

    // NOT on all 4 bits
    static int flip(int n) {
        int result = 0;
        for (int i = 0; i < 4; i++) {
            result |= Gates.not((n >> i) & 1) << i;
        }
        return result;
    }

    static int bitwise(int a, int b, boolean isAnd) {
        int result = 0;
        for (int i = 0; i < 4; i++) {
            int x = (a >> i) & 1;
            int y = (b >> i) & 1;
            result |= (isAnd ? Gates.and(x, y) : Gates.or(x, y)) << i;
        }
        return result;
    }
}
