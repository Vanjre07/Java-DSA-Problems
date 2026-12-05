import java.util.*;
public class IPO_LT502 {
    static class Pair{
        int capital;
        int profit;
        Pair(int first,int second){
            this.capital = first;
            this.profit = second;
        }
    }

    public static int IPO(int k,int w,int[]profit,int[]capital){
        PriorityQueue<Pair> minCapital = new PriorityQueue<>((x,y) -> x.capital - y.capital);
        PriorityQueue<Integer> maxProfit = new PriorityQueue<>((x,y) -> Integer.compare(y,x));

        int n = profit.length;
        for(int i = 0; i < n; i++){
            minCapital.offer(new Pair(capital[i],profit[i]));
        }

        for(int i = 0; i < k; i++){
            while(!minCapital.isEmpty() && minCapital.peek().capital <= w){
                Pair p = minCapital.poll();

                maxProfit.offer(p.profit);
            }
            if(maxProfit.isEmpty()) break;

            w += maxProfit.poll();
        }
        return w;
    }
    public static void main(String[] args) {
        int k = 2;
        int w = 0;
        int[] profit = {1, 2, 3};
        int[] capital = {0, 1, 1};

        int finalCapital = IPO(k, w, profit, capital);
        System.out.println("Maximum capital after " + k + " projects: " + finalCapital);
    }
}
