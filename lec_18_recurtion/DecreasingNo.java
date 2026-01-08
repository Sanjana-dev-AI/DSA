class DecreasingNo {
    public static void main(String[] args) {
        Dec d = new Dec();
        d.DecNo(10);
    }
}

class Dec {
    void DecNo(int n) {
        if (n == 0) {
            return;
        }
        System.out.println(n);
        DecNo(n - 1);
    }
}
