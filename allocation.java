import java.util.*;
public class allocation {
    public static int canPlace(int val, int[] arr)
    {
        int sum = 0;
        int count = 1;
        for(int i = 0; i < arr.length; i++)
        {
            if(sum + arr[i] <= val) sum += arr[i];
            else
            {
                sum = arr[i];
                count ++;
            }
        }
        return count;
    }
    public static void main(String args[])
    {
        int arr[] = {12, 34, 67, 90};
        int total = 2;
        int low = 0, high = 0;
        for(int i = 0; i < arr.length; i++)
        {
            low = Math.max(low, arr[i]);
            high += arr[i];
        }
        while(low < high)
        {
            int mid = (low + high) / 2;
            if(canPlace(mid, arr) > total)
            {
                low = mid + 1;
            }
            else high = mid - 1;

        }
        System.out.print(low);

    }
}
