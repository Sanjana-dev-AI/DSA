import java.util.Stack;

class duplicate_para {

    public static boolean isvalid(String str) {
        Stack<Character> s = new Stack<>();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            // Closing bracket
            if (ch == ')') {
                int count = 0;

                while (!s.isEmpty() && s.peek() != '(') {
                    s.pop();
                    count++;
                }

                if (count == 0) {
                    return true;  // Duplicate parentheses found
                } else {
                    s.pop(); // remove opening '('
                }

            } else {
                // Opening bracket or other character
                s.push(ch);
            }
        }
        return false;
    }

    public static void main(String[] args) {
        String str = "(a+b)*(c-d)";
        String str1 = "(((a+b)+(c-d)))";

        System.out.println(isvalid(str));   // false
        System.out.println(isvalid(str1));  // false
    }
}