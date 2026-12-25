// Uses recursion to try every combination of inputs.
public class TruthTable {
    static void print(int[] bits, int position) {
        if (position == bits.length) {            // base case: all inputs filled
            int[] out = Adder.fullAdder(bits[0], bits[1], bits[2]);
            System.out.println(bits[0] + " " + bits[1] + " " + bits[2]
                    + "  |  " + out[0] + "    " + out[1]);
            return;
        }
        for (int v = 0; v <= 1; v++) {            // try 0, then 1
            bits[position] = v;
            print(bits, position + 1);
        }
    }
}
