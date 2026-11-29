import java.util.*;
public class No_of_Distinct_Islands {
    public static int Islands(int[][]grid){
        int n = grid.length;
        int m = grid[0].length;
        boolean[][]vis = new boolean[n][m];
        HashSet<ArrayList<Integer>> set = new HashSet<>();

        for(int row = 0; row < n; row++){
            for(int col = 0; col < m; col++){
                if(!vis[row][col] && grid[row][col] == 1){
                    ArrayList<Integer> list = new ArrayList<>();
                    DFS(row,col,grid,vis,n,m,list,row,col);
                    set.add(list);
                }
            }
        }
        return set.size();
    }

    private static void DFS(int row,int col,int[][]grid,boolean[][]vis,int n,int m,ArrayList<Integer> list,int row0,int col0){
        vis[row][col] = true;
        int[]delrow = {-1,0,1,0};
        int[]delcol = {0,1,0,-1};

        list.add(row - row0);
        list.add(col - col0);

        for(int i = 0; i < 4; i++){
            int nrow = row + delrow[i];
            int ncol = col + delcol[i];

            if(nrow >= 0 && nrow < n
            && ncol >= 0 && ncol < m
            && !vis[nrow][ncol] && grid[nrow][ncol] == 1){
                DFS(nrow,ncol,grid,vis,n,m,list,row0,col0);
            }
        }
    }
    public static void main(String[] args) {
        int[][] grid = {
                {1, 1, 0, 1, 1},
                {1, 0, 0, 0, 0},
                {0, 0, 0, 1, 1},
                {1, 1, 0, 1, 0}
        };

        System.out.println("Number of distinct islands: " + Islands(grid));
    }
}

