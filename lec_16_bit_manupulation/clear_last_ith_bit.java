public class clear_last_ith_bit {
    public static void main(String[] args) {

        int n = 19;   // 11101

        n = n & (~15);
/*or


        int n = 29;
        int k = 4;

        n = n ^ ((1 << k) - 1);

*/
        System.out.println(n);  // Output: 16
    }
}
 