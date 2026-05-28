public class MaxEle {
    static int tree[];

      static int n;

    public static void init(int num[]) {
      n = num.length;
        tree = new int[4 * num.length];
    }
    public static int buildST(int num[], int i, int start, int end) {

        // Leaf node
        if (start == end) {
            tree[i] = num[start];
            return tree[i];
        }

        int mid = (start + end) / 2;
        int left = buildST(num, 2 * i + 1, start, mid);
        int right = buildST(num, 2 * i + 2, mid + 1, end);
        tree[i] = Math.max(tree[2 * i + 1], tree[2 * i + 2]);
        return tree[i];
    }
    public static int getMax(int qi, int qj) {
       
        return getMaxUtil(0, 0, n - 1, qi, qj);
    }
    public static void update(int num[],int idx,int newVal){
        num[idx]=newVal;
        int n=num.length;
        updateUtil(0,0,n-1,idx,newVal);// segment tree update
    }
    public static void updateUtil(int i,int si,int sj,int idx,int newVal){
        if(idx>sj || idx<si){
            return;
        }
        tree[i]=Math.max(tree[i], newVal);
        if(si!=sj){
            int mid=(si+sj)/2;
            updateUtil(2*i+1,si,mid,idx,newVal); // left child
            updateUtil(2*i+2,mid+1,sj,idx,newVal);// right child
        }
    }
    public static int getMaxUtil(int i, int si, int sj, int qi, int qj) {
        // No overlap
        if (qj < si || qi > sj) {
            return Integer.MIN_VALUE;//-infinity
        }
        // Complete overlap
        else if (si >= qi && sj <= qj) {
            return tree[i];
        }
        // Partial overlap
        else {
            int mid = (si + sj) / 2;
            int left = getMaxUtil(2 * i + 1, si, mid, qi, qj);
            int right = getMaxUtil(2 * i + 2, mid + 1, sj, qi, qj);
            return Math.max(left, right);
        }
    }

public static void main(String args[]) {
        int num[] = {6,8,-1,2,17,1,3,2,4};
        int n = num.length;
        init(num);
        buildST(num, 0, 0, n - 1);
         for (int i = 0; i <tree.length; i++) {
             System.out.print(tree[i] + " ");
         }
         System.out.println();
         int maxEle=getMax(2, 5);
         System.out.println(maxEle);
          update(num, 2, 20);
          maxEle=getMax(2, 5);
         System.out.println(maxEle);

    }

}