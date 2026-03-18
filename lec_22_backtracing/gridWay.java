class gridWay{
  public static int  gridWays(int n,int m,int row,int col){
    // base condition
    if(row==n-1 && col==m-1){//condition for last cell
      return 1;
    }
    if(row==n || col==m){//boundary cross condition
      return 0;
    }
    int count=0;
    count+=gridWays(n,m,row+1,col);
    count+=gridWays(n,m,row,col+1);
    return count;}
  public static void main(String args[]){
    int n=3,m=3;
    System.out.println(gridWays(n,m,0,0));
  }
}