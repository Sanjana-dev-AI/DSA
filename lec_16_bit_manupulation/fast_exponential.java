import java.util.*;

public class fast_exponential {
    public static void main(String[] args) {

        int ans = 1;
        int n = 8;   // power
        int a = 5;   // base

        while (n > 0) {
            if ((n & 1) == 1) {
                ans = ans * a;
            }
            a = a * a;
            n = n >> 1;
        }

        System.out.println(ans);
    }
}
