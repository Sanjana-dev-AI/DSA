class Max_str {
    public static void main(String[] args) {
        String str = "sanjana";
        String str2 = "sanajanaa";

        for (int i = 0; i < str.length(); i++) {
             
                if (str.charAt(i) > str2.charAt(i)) {
                    System.out.print(str.charAt(i));
                } else {
                    System.out.print(str2.charAt(i));
                }
            
        }
    }
}
