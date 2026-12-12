import java.util.*;
public class Paint {
    public static void Block(int n,int k,int r){
        if(n < 2 * r || (k == 1 && r > 1)){
            System.out.print(-1);
            return;
        }

        int firstblock = n - 2 * r;
        int[]ans = new int[n];
        int index = 0;
        for(int i = 0; i < firstblock; i++){
            ans[index++] = 1;
        }
        int color = 2;

        for(int i = 0; i < r; i++){
            ans[index++] = color;
            ans[index++] = color;
            if(color == 2)  color = 1;
            else color = 2;
        }

        for(int i = 0; i < n; i++){
            if(i > 0)
                System.out.print(" ");
            System.out.println(ans[i]);
        }
    }
    public static void main(String[] args) {
        Block(5,2,2);

    }
}
