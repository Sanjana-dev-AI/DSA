import java.util.*;

public class IndianCoin  {
    public static void main(String args[]) {

        Integer coins[] = {1,2,5,10,20,50,100,200,500,2000};

        // Descending order sort
        Arrays.sort(coins, Collections.reverseOrder());

        int countOfCoins = 0;
        int amount = 2000;

        ArrayList<Integer> ans = new ArrayList<>();

        for(int i = 0; i < coins.length; i++){
            if(amount >= coins[i]){
                while(coins[i] <= amount){
                    countOfCoins++;
                    ans.add(coins[i]);
                    amount -= coins[i];
                }
            }
        }

        // Print coins used
        System.out.println("Coins used: " + ans);

        // Print total count
        System.out.println("Total coins used: " + countOfCoins);
    }
}