import java.util.*;
public class Detect_Cycle_Graph_DFS {
    public static boolean isCycle(ArrayList<ArrayList<Integer>> adj){
        int v = adj.size();
        boolean[]vis = new boolean[v];

        Arrays.fill(vis,false);

        for(int i = 0; i < v; i++){
            if(!vis[i]){
                if(DFS(i,-1,v,adj,vis)) return true;
            }
        }

        return false;
    }

    private static boolean DFS(int src,int parent,int v,ArrayList<ArrayList<Integer>> adj,boolean[]vis){
        vis[src] = true;

        for(int adjc : adj.get(src)){
            if(!vis[adjc]){
                if(DFS(adjc,src,v,adj,vis)) return true;
            }
            else if(adjc != parent){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int[][] edges = {{1, 2}, {0, 2}, {0, 1, 3}, {2}};
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int[] neighbors : edges) {
            ArrayList<Integer> list = new ArrayList<>();
            for (int neighbor : neighbors) {
                list.add(neighbor);
            }
            adj.add(list);
        }

        System.out.println(isCycle(adj));
    }
}
