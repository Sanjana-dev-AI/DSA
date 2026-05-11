import java.util.*;

class FloodFill {

    public void helper(int[][] image, int sr, int sc,int color, boolean[][] vis, int orgCol) {

        // boundary condition
        if (sr < 0 || sc < 0 ||
            sr >= image.length || sc >= image[0].length ||
            vis[sr][sc] ||
            image[sr][sc] != orgCol) {

            return;
        }

        // mark visited
        vis[sr][sc] = true;

        // change color
        image[sr][sc] = color;

        // 4 directions
        helper(image, sr + 1, sc, color, vis, orgCol);
        helper(image, sr - 1, sc, color, vis, orgCol);
        helper(image, sr, sc + 1, color, vis, orgCol);
        helper(image, sr, sc - 1, color, vis, orgCol);
    }

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        boolean vis[][] = new boolean[image.length][image[0].length];
        int orgCol = image[sr][sc];
        // if already same color
        if (orgCol == color) {
            return image;
        }
        helper(image, sr, sc, color, vis, orgCol);
        return image;
    }

    // MAIN METHOD
    public static void main(String args[]) {

        FloodFill obj = new FloodFill();

        int image[][] = {
            {1, 1, 1},
            {1, 1, 0},
            {1, 0, 1}
        };

        int sr = 1;
        int sc = 1;
        int color = 2;

        int ans[][] = obj.floodFill(image, sr, sc, color);

        // print output
        for (int i = 0; i < ans.length; i++) {

            for (int j = 0; j < ans[0].length; j++) {

                System.out.print(ans[i][j] + " ");
            }

            System.out.println();
        }
    }
}