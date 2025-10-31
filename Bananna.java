import java.util.*;
public class Bananna {
    public static boolean check(int mid, int[] arr, int h)
    {
        int val = 0;
        int n = arr.length;
        for(int  i = 0; i < n; i++)
        {
            val += Math.ceil((double)arr[i] / (double)mid);
        }
        return val <= h; 
    }
    public static void main(String args[])
   {
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       int arr[] = new int[n];
       for(int i = 0; i < n; i++)
       {
        arr[i] = sc.nextInt();
       }
       int h = sc.nextInt();
       int low = 0, high = 0;
       for(int i = 0; i < n; i++)
       {
        high = Math.max(arr[i], high);
       }
       while(low <= high)
       {
        int mid = (low + high) / 2;
        if(check(mid, arr, h)) high = mid - 1;
        else low = mid + 1;
       }
       System.out.print(low);
   } 
}
