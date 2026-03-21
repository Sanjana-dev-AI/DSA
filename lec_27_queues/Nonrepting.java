import java.util.*;

public class Nonrepting {

  // Function to print first non-repeating character at each step
  public static void printNonRepeating(String str) {
    
    int freq[] = new int[26]; // frequency array for 'a' to 'z'
    Queue<Character> q = new LinkedList<>(); // queue to store characters

    // loop through each character of string
    for (int i = 0; i < str.length(); i++) {
      
      char ch = str.charAt(i); // current character
      
      q.add(ch); // add character to queue
      freq[ch - 'a']++; // increase frequency of character

      // remove elements from queue if they are repeating
      while (!q.isEmpty() && freq[q.peek() - 'a'] > 1) {
        q.remove(); // remove repeating character
      }

      // check if queue is empty
      if (q.isEmpty()) {
        System.out.print("-1 "); // no non-repeating character
      } else {
        System.out.print(q.peek() + " "); // first non-repeating character
      }
    }

    System.out.println(); // for new line
  }

  public static void main(String args[]) {
    
    String str = "aabccxb"; // input string
    
    printNonRepeating(str); // function call
  }
}