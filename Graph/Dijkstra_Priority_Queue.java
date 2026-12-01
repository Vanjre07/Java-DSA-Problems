import java.util.*;
public class Dijkstra_Priority_Queue {
    static class Pair{
        int first;
        int second;
        Pair(int first,int second){
            this.first = first;
            this.second = second;
        }
    }

    public static int[] Dijkstra(int V,ArrayList<ArrayList<ArrayList<Integer>>> adj,int s){
        PriorityQueue<Pair> pq = new PriorityQueue<>((x,y) -> x.first - y.first);
        int[]dis = new int[V];
        Arrays.fill(dis,Integer.MAX_VALUE);
        dis[s] = 0;

        pq.add(new Pair(s,0));

        while(!pq.isEmpty()){
            Pair p = pq.poll();

            int distance = p.first;
            int node = p.second;

            for(int i = 0; i < adj.get(node).size(); i++){
                int edgeWeight = adj.get(node).get(i).get(1);
                int adjNode = adj.get(node).get(i).get(0);

                if(distance + edgeWeight < dis[adjNode]){
                    dis[adjNode] = distance + edgeWeight;
                    pq.add(new Pair(dis[adjNode],adjNode));
                }
            }
        }
        return dis;
    }
    public static void main(String[] args) {
        int V = 5;
        ArrayList<ArrayList<ArrayList<Integer>>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // Add each undirected edge in both directions as {neighbor, weight}.
        adj.get(0).add(new ArrayList<>(Arrays.asList(1, 2)));
        adj.get(1).add(new ArrayList<>(Arrays.asList(0, 2)));
        adj.get(0).add(new ArrayList<>(Arrays.asList(2, 4)));
        adj.get(2).add(new ArrayList<>(Arrays.asList(0, 4)));
        adj.get(1).add(new ArrayList<>(Arrays.asList(2, 1)));
        adj.get(2).add(new ArrayList<>(Arrays.asList(1, 1)));
        adj.get(1).add(new ArrayList<>(Arrays.asList(3, 7)));
        adj.get(3).add(new ArrayList<>(Arrays.asList(1, 7)));
        adj.get(2).add(new ArrayList<>(Arrays.asList(4, 3)));
        adj.get(4).add(new ArrayList<>(Arrays.asList(2, 3)));
        adj.get(3).add(new ArrayList<>(Arrays.asList(4, 1)));
        adj.get(4).add(new ArrayList<>(Arrays.asList(3, 1)));

        int source = 0;
        System.out.println("Distances from source " + source + ": "
                + Arrays.toString(Dijkstra(V, adj, source)));
    }
}
