import java.util.*;
public class aggressiveCow {
    public static boolean caWePlace(int mid, int[] arr, int k)
    {
        int count = 1;
        int start = arr[0];
        // iterating the loop of array
        for(int i = 1; i < arr.length; i++)
        {
            //check if the dstance between them is grater than or equal to the mid value
            if(arr[i] - start >= mid )
            {
                count ++;
                start = arr[i];
            }
        }
        //check if the cows we can keep is greater than the available cows
        if(count >= k) return true;
        return false;
    }
    public static void main(String args[])
    {
        int N = 6, k = 4;
        int arr[] = {0,3,4,7,10,9};
        //sorting the array
        Arrays.sort(arr);
        int max = arr[0];
        for(int i = 1; i < N; i++)
        {
            max = Math.max(arr[i], max);
        }
        int low = 1, high = max;
        //for iteration of the range 
        while(low <= high)
        {
            int mid = (low + high)/2;
            // function to check wheter we can place the cow
            if(caWePlace(mid, arr,k)) low = mid + 1;
            else high = mid - 1;  
        }
        System.out.print(high) ;
    }
}
