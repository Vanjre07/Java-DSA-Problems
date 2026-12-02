import java.util.*;
public class Dijkstra_Algorithm_Print_Path {

    static class Pair{
        int distance;
        int node;
        Pair(int distance,int node){
            this.distance = distance;
            this.node = node;
        }
    }

    public static List<Integer> Dijkstra(int n,int m, int [][]edges){
        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();

        for(int i = 0; i <= n; i++){
            adj.add(new ArrayList<>());
        }

        for(int i = 0; i < m; i++){
            adj.get(edges[i][0]).add(new Pair(edges[i][1],edges[i][2]));
            adj.get(edges[i][1]).add(new Pair(edges[i][0],edges[i][2]));
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>((x,y) -> (x.distance - y.distance));

        int[]distance = new int[n+1];
        int[]parent = new int[n+1];
        Arrays.fill(distance,Integer.MAX_VALUE);

        for(int i = 0; i <= n; i++)
            parent[i] = i;

        distance[1] = 0;
        pq.add(new Pair(0,1));

        while(!pq.isEmpty()){
            Pair p = pq.poll();
            int dis = p.distance;
            int node = p.node;

            for(Pair it : adj.get(node)){
                int adjNode = it.distance;
                int adW = it.node;
                if(dis + adW < distance[adjNode]){
                    distance[adjNode] = dis + adW;
                    pq.add(new Pair(dis + adW,adjNode));
                    parent[adjNode] = node;
                }
            }
        }

        List<Integer> path = new ArrayList<>();
        if(distance[n] == Integer.MAX_VALUE){
            path.add(-1);
            return path;
        }

        int node = n;
        while(parent[node] != node){
            path.add(node);
            node = parent[node];
        }
        path.add(1);
        Collections.reverse(path);
        return path;
    }
    public static void main(String[] args) {
        int n = 5;
        int m = 6;
        int[][] edges = {
                {1, 2, 2},
                {1, 3, 4},
                {2, 3, 1},
                {2, 4, 7},
                {3, 5, 3},
                {4, 5, 1}
        };

        List<Integer> path = Dijkstra(n, m, edges);
        for (int i = 0; i < path.size(); i++) {
            if (i > 0) System.out.print(" ");
            System.out.print(path.get(i));
        }
        System.out.println();
    }
}
