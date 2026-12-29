/*Chai Break Buddies

Two teams take chai breaks. a[i] is the time (in minutes) when a person from Team A arrives, and b[j] is the same for Team B. Both arrays are sorted.

Two people from different teams can share a table if their arrival times differ by at most k minutes. Each person can be paired only once.

Return the maximum number of pairs.

Example 1

Input:  a = [1, 4, 9, 15], b = [3, 5, 16, 20], k = 1
Output: 2

The pairs can be (4, 3) and (15, 16).

Example 2

Input:  a = [2, 3, 4], b = [3, 4, 5], k = 0
Output: 2

The pairs are (3, 3) and (4, 4).

Constraints: 1 ≤ n, m ≤ 10^5, 0 ≤ a[i], b[j], k ≤ 10^9

Target: O(n + m) time, O(1) extra space. */
import java.util.*;
public class ChaiBreak {

    public static int pairs(int[] a,int[] b,int k){
        int i=0;
        int j=0;
        int pair=0;
        while(i<a.length && j<b.length){
            if(Math.abs(a[i]-b[j])<=k){
                pair++;
                i++;
                j++;
            }
            else if(a[i]>b[j]){
                j++;
            }
            else{
                i++;
            }
            }
        }
        return pair;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int k = sc.nextInt();

        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int[] b = new int[m];
        for (int j = 0; j < m; j++) {
            b[j] = sc.nextInt();
        }

        System.out.println(pairs(a, b, k));
        sc.close();
    }
}
