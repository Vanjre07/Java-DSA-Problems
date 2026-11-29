import java.util.*;
public class Detect_Cycle_graph_BFS {
    static class Pair{
        int first;
        int second;
        Pair(int first,int second){
            this.second = second;            this.first = first;

        }
    }
    public static boolean isCycle(ArrayList<ArrayList<Integer>>list){
        int v = list.size();
        boolean []vis = new boolean[v];

        Arrays.fill(vis,false);

        for(int i = 0; i < v; i++){
            if(!vis[i])
                if(BFS(i,v,list,vis))
                    return true;
        }
        return false;
    }

    private static boolean BFS(int src,int v,ArrayList<ArrayList<Integer>> list,boolean[]vis){
        Queue<Pair> q = new LinkedList<>();
        vis[src] = true;

        q.add(new Pair(src,-1));

        while(!q.isEmpty()){
            Pair p = q.poll();
            int node = p.first;
            int parent = p.second;

            for(int adj : list.get(node)){
                if(!vis[adj]){
                    vis[adj] = true;
                    q.add(new Pair(adj,node));
                }
                else if(parent != adj){
                    return true;
                }
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int adj[][] = {{1, 2}, {0, 2}, {0, 1, 3}, {2}};
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();

        for (int[] neighbors : adj) {
            ArrayList<Integer> edges = new ArrayList<>();
            for (int neighbor : neighbors) {
                edges.add(neighbor);
            }
            list.add(edges);
        }

        System.out.println(isCycle(list));
    }
}
