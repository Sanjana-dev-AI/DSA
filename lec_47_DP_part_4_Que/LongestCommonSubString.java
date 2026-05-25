public class LongestCommonSubString{
  public static int lcs(String s1, String s2){
    int m = s1.length();
    int n = s2.length();

    int dp[][] = new int[m+1][n+1];
    // initialization

    for(int i = 1; i <= m; i++){
     dp[i][0] = 0;
    }
    for(int j = 0; j <= n; j++){
     dp[0][j] = 0;
    }
// bottom-up approach
    int answer = 0;
    for(int i = 1; i <= m; i++){
      for(int j = 1; j <= n; j++){
        if(s1.charAt(i-1) == s2.charAt(j-1)){
          dp[i][j] = dp[i-1][j-1] + 1;
          answer = Math.max(answer, dp[i][j]);
        } else {
          dp[i][j] = 0;
        }
      }
    }

    return answer;
  }

  public static void main(String[]args){
    String s1 = "ABCDE";
    String s2 = "ABGCE";
    System.out.println(lcs(s1,s2));

  }
}