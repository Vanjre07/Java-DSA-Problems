import java.util.*;
public class Topological_Sort_Kahn_Algo {
    public static int[] Kahn_Algo(int V,List<List<Integer>> adj){
        int[]vis = new int[V];
        Stack<Integer> stack = new Stack<>();

        for(int i = 0; i < V; i++){
            if(vis[i] == 0){
                DFS(i,vis,stack,adj);
            }
        }

        int[]ans = new int[V];
        int i = 0;

        while(!stack.isEmpty()){
            ans[i++] = stack.peek();
            stack.pop();
        }
        return ans;
    }

    private static void DFS(int src,int[]vis,Stack<Integer> stack,List<List<Integer>>adj){
        vis[src] = 1;

        for(int it : adj.get(src)){
            if(vis[it] == 0){
                DFS(it,vis,stack,adj);
            }
        }
        stack.push(src);
    }
    public static void main(String[] args) {
        int V = 6;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // Directed edges: 5->2, 5->0, 4->0, 4->1, 2->3, 3->1
        adj.get(5).add(2);
        adj.get(5).add(0);
        adj.get(4).add(0);
        adj.get(4).add(1);
        adj.get(2).add(3);
        adj.get(3).add(1);

        int[] order = Kahn_Algo(V, adj);
        if (order.length == 0) {
            System.out.println("The graph contains a cycle; topological ordering is not possible.");
        } else {
            System.out.println("Topological order: " + Arrays.toString(order));
        }
    }
}
