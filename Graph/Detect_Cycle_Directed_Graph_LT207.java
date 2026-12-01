import java.util.*;
public class Detect_Cycle_Directed_Graph_LT207 {
    private static boolean isCycle(int[][]graph,int v){
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0; i < v; i++)
            adj.add(new ArrayList<>());

        for(int i = 0; i < v; i++){
            int u = graph[i][1];
            int vi = graph[i][0];

            adj.get(u).add(vi);
        }

        int []vis = new int[v];
        int[] paths = new int[v];

        for(int i = 0; i < graph.length; i++){
            if(vis[i] == 0){
                if(DFS(i,adj,vis, paths))  return false;
            }
        }
        return true;
    }

    private static boolean DFS(int src,ArrayList<ArrayList<Integer>> adj,int[]vis,int[] paths){
        vis[src] = 1;
        paths[src] = 1;

        for(int it : adj.get(src)){
            if(vis[it] == 0){
                if(DFS(it,adj,vis, paths)) return true;
            }
            else if(paths[it] == 1)   return true;
        }
        return false;
    }
    public static void main(String[] args) {
        int numCourses = 2;
        // Each row is {course, prerequisite}.
        int[][] prerequisites = {{1, 0}, {0, 1}};

        System.out.println("Can finish all courses: " + isCycle(prerequisites, numCourses));
    }
}
