import java.util.*;
public class Spacing_Street_Lamp {
    public static int Lamp(int n,int g,int[]pos){
        Arrays.sort(pos);
        int[]b = new int[n];
        for(int i = 0; i < n; i++)
            b[i] = pos[i] - i * g;

        Arrays.sort(b);
        int x = b[n / 2];
        int cost = 0;
        for(int i = 0; i < n; i++){
            cost += Math.abs(b[i] - x);
        }
        return cost;
    }
    public static void main(String[] args) {
        int n = 2;
        int g = 3;
        int[]pos = {0,5};

        System.out.print(Lamp(n,g,pos));
    }
}
