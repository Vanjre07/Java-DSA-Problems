import java.util.*;
public class Library_Shelves {
    /*
    A librarian has N books. The i-th book has thickness t[i]. A shelf can hold books with a total thickness of at most W.
Books must be placed in the given order. If the next book does not fit on the current shelf, start a new shelf. Find the
minimum number of shelves needed.
Input: N and W, followed by N integers representing book thicknesses.
Output: Minimum number of shelves, or −1 if any book is thicker than W.

Assumption: 1 ≤ t[i] and W; each book must fit on    a shelf by itself.

Sample
Input:
5 10
4 3 5 2 6
Output: 3
Shelves: [4, 3] [5, 2] [6]
     */
    public static int Shelves(int[]t,int N,int W){
        int shelves = 1;
        int sum = 0;

        for(int i = 0; i < N; i++){
            if(t[i] > W)    return -1;

            if(sum + t[i] > W){
                shelves++;
                sum = t[i];
            }
            else sum += t[i];
        }
        return shelves;
    }
    public static void main(String[] args) {

    }
}
