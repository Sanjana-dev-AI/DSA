  //   public static boolean getPath(Node root,int n,ArrayList<Node> path){

  //       if(root==null){
  //         return false;
  //       }
  // path.add(root);
  // if(root.data==n){
  //   return true;
  // }
  // boolean foundLeft=getPath(root.left, n, path);
  // boolean foundRight=getPath(root.right, n, path);
  // if(foundLeft || foundRight){
  //   return true;
  // }
  // //backtracking
  // path.remove(path.size()-1);
  // return false;
  //   }

  //   public static Node lca(Node root,int n1,int n2){
  //     ArrayList<Node> path1=new ArrayList<>();
  //     ArrayList<Node> path2=new ArrayList<>();

  //     getPath(root,n1,path1);
  //     getPath(root,n2,path2);
  //     //last common ancestor
  //     int i=0;
  //     for(;i<path1.size() && i<path2.size();i++){
  //       if(path1.get(i) != path2.get(i)){
  //           break;
  //       }
  //     }
  //     //last common ancestor is at index i-1
  //     Node lcaNode = path1.get(i-1);
  //     return lcaNode;
  //   }
