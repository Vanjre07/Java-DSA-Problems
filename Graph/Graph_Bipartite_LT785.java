import java.util.*;
public class Graph_Bipartite_LT785 {
    private static boolean Bipartite(int[][]graph){
        int v = graph.length;;
        int[]color = new int[v];
        Arrays.fill(color,-1);

        ArrayList<ArrayList<Integer>> list = new ArrayList<>();

        for(int i = 0; i < v; i++){
            list.add(new ArrayList<>());
        }

        for(int i = 0; i < v; i++){
            for(int j = 0; j < graph[i].length; j++){
                list.get(i).add(graph[i][j]);
            }
        }

        for(int i = 0; i < v; i++){
            if(color[i] == -1){
                if(!DFS(i,0,color,list)) return false;
            }
        }
        return true;
    }

    private static boolean DFS(int node,int col,int[]color,ArrayList<ArrayList<Integer>> list){
        color[node] = col;

        for(int it : list.get(node)){
            if(color[it] == -1){
                if(!DFS(it,1 - col,color,list)) return false;
            }
            else if(color[it] == col)   return false;
        }
        return true;
    }
    public static void main(String[] args) {
        int[][] graph = new int[][]{{1, 2, 3}, {0, 2}, {0, 1, 3}, {0, 2}};

        System.out.print(Bipartite(graph));
    }
}
