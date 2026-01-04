class Palindrom_str {
    public static void main(String[] args) {
        String str = "sajana";
        int n = str.length();
        boolean p = false; 

        for (int i = 0; i < n/2 ; i++) {
            if (str.charAt(i) == str.charAt(n - i - 1)) {
                p = true; 
                break;
            }
        }

        if (p) {
            System.out.println(str + " is a palindrome");
        } else {
            System.out.println(str + " is not a palindrome");
        }
    }
}
