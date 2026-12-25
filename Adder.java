// Adds numbers using only gates.
public class Adder {
    // Adds three bits. Returns {sum, carry}
    static int[] fullAdder(int a, int b, int carryIn) {
        int first = Gates.xor(a, b);
        int sum = Gates.xor(first, carryIn);
        int carry = Gates.or(Gates.and(a, b), Gates.and(first, carryIn));
        return new int[] { sum, carry };
    }

    // Adds two 4-bit numbers (0 to 15), one bit at a time from the right
    static int add4(int a, int b, int carry) {
        int result = 0;
        for (int i = 0; i < 4; i++) {
            int[] out = fullAdder((a >> i) & 1, (b >> i) & 1, carry);
            result = result | (out[0] << i);
            carry = out[1];
        }
        return result;   // only 4 bits are kept
    }
}
