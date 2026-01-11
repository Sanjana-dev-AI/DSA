class Friends_pairing_pro {
    public static void main(String args[]) {
        Friends_pairing_pro1 f = new Friends_pairing_pro1();
        int n = 4;
        System.out.println(f.friends_pairing(n));
    }
}

class Friends_pairing_pro1 {
    int friends_pairing(int n) {
        // base case
        if (n == 0 || n == 1) {
            return 1;
        }
        if (n == 2) {
            return 2;
        }

        // recursive case
        // single
        int fnm1 = friends_pairing(n - 1);

        // pair
        int fnm2 = friends_pairing(n - 2);
        int pairways = (n - 1) * fnm2;

        return fnm1 + pairways;
    }
}
