class Path{
  public static void main(String[]args){
   String path="WNEENESENNN";
   int n=path.length();
   int x=0;
   int y=0;
   int x1=0;
   int y1=0;
   double d;

   for(int i=0;i<n;i++){
    if(path.charAt(i)=='N')
    {
      y++;
    }
    else if( path.charAt(i)=='S')
    {
      y--;
    }
    else if( path.charAt(i)=='E')
    {
      x++;
    }
    else{
    x--;
    }
   }
    System.out.println( "position is :" +" " +x + "," + y);
    d = Math.sqrt(Math.pow(x - x1, 2) + Math.pow(y - y1, 2));
    System.out.print( "shortest path:"+d);
  }
}