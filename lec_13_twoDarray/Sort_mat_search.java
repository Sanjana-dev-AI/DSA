class Sort_mat_search {

  public static int Sort(int matrix[][], int key){

    int row = 0;
    int col = matrix[0].length - 1;

    while(row < matrix.length && col >= 0){

      if(matrix[row][col] == key){
        System.out.println("Found at : " + row + " " + col);
        return 1;
      }

      else if(matrix[row][col] > key){
        col--;
      }

      else{
        row++;
      }
    }

    System.out.println("Not Found");
    return -1;
  }

  public static void main(String[] args) {

    int matrix[][] = {
      {1,2,3},
      {4,5,6},
      {7,8,9}
    };

    Sort(matrix,5);
  }
}