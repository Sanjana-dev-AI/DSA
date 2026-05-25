public class EditDistance{
  //O(n*m) time and space complexity
  public static int editDistance(String word1, String word2) {
    int n = word1.length();
    int m = word2.length();
    int[][] dp = new int[n+1][m+1];
    // initialization
    for(int i=0; i<=n; i++){
      for(int j=0; j<=m; j++){
        if(i == 0) dp[i][j] = j;
        else if(j == 0) dp[i][j] = i;
      }
    }
  
  // bottom-up approach
    for(int i=1; i<=n; i++){
      for(int j=1; j<=m; j++){
        if(word1.charAt(i-1) == word2.charAt(j-1)){
          dp[i][j] = dp[i-1][j-1];
        } else {
          int insertOp = dp[i][j-1] + 1;
          int deleteOp = dp[i-1][j] + 1;
          int replaceOp = dp[i-1][j-1] + 1;
          dp[i][j] = Math.min(insertOp, Math.min(deleteOp, replaceOp));
        }
      }
    }

    return dp[n][m];
  }
  public static void main(String[] args){
    String word1 = "horse";
    String word2 = "ros"; 
    System.out.println(editDistance(word1, word2));
  }
}