/*Candle Duel

You have a row of candles, where h[i] is the height of the i-th candle. In each round, you light the leftmost and rightmost remaining candles. Both burn until the shorter one is gone.

The burnt-out candle is removed.
The other candle stays, at its reduced height.
If both burn out together, remove both.

Continue until at most one candle remains. Return the number of rounds and the height of the surviving candle (0 if none survives).

Example 1

Input:  h = [5, 3, 4, 2]
Output: rounds = 3, survivor = 2
Round	Candles before	What happens
1	[5, 3, 4, 2]	2 burns out, 5 becomes 3
2	[3, 3, 4]	3 burns out, 4 becomes 1
3	[3, 1]	1 burns out, 3 becomes 2*/
import java.util.*;
public class CandleDuel{
    static int round=0;
    static int sur=0;
    public static void duel(int[] nums){
        int i=0;
        int j=nums.length-1;
        while(i<j){
            round++;
            if(nums[i]>nums[j]){
                nums[i]-=nums[j];
                nums[j]=0;
                j--;
            }
            else if(nums[i]<nums[j]){
                nums[j]-=nums[i];
                nums[i]=0;
                i++;
            }
            else{
                nums[i]=nums[j]=0;
                i++;
                j--;
            }
            sur=(i==j)?nums[i]:0;
        }
        
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] nums=new int[n];
        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();

        }
        
        duel(nums);
        System.out.println("Survivor "+sur+" Round "+round);
        sc.close();
    }
}