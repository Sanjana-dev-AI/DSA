public class update_ith_bit {
    public static void main(String[] args) {

        int n = 10;      // 1010
        int i = 2;       // position
        int newBit = 1;  // 0 or 1

        n = (n & ~(1 << i)) | (newBit << i);

        System.out.println(n);
    }
}
