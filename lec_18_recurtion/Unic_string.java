class Unic_string {
    public static void main(String[] args) {
        Unic_string u = new Unic_string();
        String str = "apnacollege";
        boolean[] map = new boolean[26];
        u.unic1(str, 0, new StringBuilder(), map);
    }

    public void unic1(String str, int index, StringBuilder newStr, boolean[] map) {
        // base case
        if (index == str.length()) {
            System.out.println("Unique string: " + newStr);
            return;
        }

        // recursive case
        char currchar = str.charAt(index);

        if (map[currchar - 'a']) {
            // duplicate found → skip character
            unic1(str, index + 1, newStr, map);
        } else {
            // unique character
            map[currchar - 'a'] = true;
            unic1(str, index + 1, newStr.append(currchar), map);
        }
    }
}
