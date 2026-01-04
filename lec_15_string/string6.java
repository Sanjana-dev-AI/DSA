class String6{
  public static void main(String[] args) {
    char arr[] = {'a', 'b', 'c','d','e','f'};
    System.out.println(arr);
// String Pool (special part of Heap):(leteral pool)
//    +----------------+
//    | "sanjana"      | <- str & str1 point here
//    +----------------+

    String str ="sanjana";
    String str1 ="sanjana";
    System.out.println(str);
    System.out.println(str1);
 // inside the heap it is creat new memory


//            heap:
//                +-----------------------+   +-----------------------+
//                | str1 object: "sanjana"|   | str2 object: "sanjana"|
//                +-----------------------+   +-----------------------+



// java is immutable
    String str1=new String("sanjana");
    String str2=new String("sanjana");
    System.out.print(str1);
    System.out.print(str2);
  }
}