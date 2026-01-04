public class bitcount {
    public static void main(String[] args) {

        int n = 8;      // number
        int count = 0;

        while (n > 0) {
            if ((n & 1) == 1) {   // last bit check
                count++;
            }
            n = n >> 1;          // right shift
        }

        System.out.println("one bit is " + count);
    }
}
