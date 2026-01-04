public class bwt_bit {
    public static void main(String[] args) {

        int n = 1023;   // example number (1111111111)
        int i = 3;      // start index (0-based)
        int j = 8;      // end index (0-based)

        int leftMask = (~0) << (j + 1);
        int rightMask = (1 << i) - 1;

        int mask = leftMask | rightMask;

        n = n & mask;

        System.out.println(n);
    }
}
