// Basic logic gates. Inputs and outputs are 0 or 1.
public class Gates {
    static int and(int a, int b) { return (a == 1 && b == 1) ? 1 : 0; }
    static int or(int a, int b)  { return (a == 1 || b == 1) ? 1 : 0; }
    static int not(int a)        { return (a == 1) ? 0 : 1; }
    // XOR gives 1 when the two inputs are different
    static int xor(int a, int b) { return or(and(a, not(b)), and(not(a), b)); }
}
