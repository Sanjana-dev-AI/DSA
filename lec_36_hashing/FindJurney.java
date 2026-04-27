import java.util.*;

public class FindJurney {

    public static String getStart(HashMap<String, String> ticket) {
        HashMap<String, String> revMap = new HashMap<>();

        // Reverse mapping
        for (String key : ticket.keySet()) {
            revMap.put(ticket.get(key), key);
        }

        // Find starting point
        for (String key : ticket.keySet()) {
            if (!revMap.containsKey(key)) {
                return key;
            }
        }

        return null;
    }

    public static void main(String args[]) {
        HashMap<String, String> ticket = new HashMap<>();

        ticket.put("Chennai", "Banglore");
        ticket.put("Mumbai", "Delhi");
        ticket.put("Goa", "Chennai");
        ticket.put("Delhi", "Goa");

        // Find start
        String start = getStart(ticket);

        System.out.print(start);

        // Print full journey
        while (start != null) {
            String next = ticket.get(start);
            if (next == null) break;
            System.out.print(" -> " + next);
            start = next;
        }
    }
}