import java.util.*;
public class reversePairs {
    public static int countPairs(int low, int mid, int high, int[] arr)
    {
        int c = 0;
        int h = mid + 1;
        for(int l = low ; l <= mid ; l++)
        {
            while(h <= high && arr[l] > 2 * arr[h]) h++;
            c += (h - (mid + 1));
        }
        return c;
    }
    public static void merge(int low,int mid, int high, int[] arr)
    {
        int c = 0;
        List <Integer> temp = new ArrayList<>();
        int l = low, h = mid+1;
        while(l <= mid && h <= high)
        {
            if(arr[l] <= arr[h])
            {
                temp.add(arr[l]);
                l++;
            } 
            else
            {
                temp.add(arr[h]);
                h++;
            }
        }
        while(l <= mid)
        {
            temp.add(arr[l]);
            l++;
        }
        while(h <= high)
        {
            temp.add(arr[h]);
            h++;
        }
        for(int i = low; i <= high; i++)
        {
            arr[i] = temp.get(i-low);
        }
    }
    public static int recursion(int low, int high, int[] arr)
    {
        int c = 0;
        if(low < high)
        {
            int mid = (low + high) / 2;
            c += recursion(low, mid, arr);
            c += recursion(mid+1, high, arr);
            c += countPairs(low, mid, high, arr); 
            merge(low, mid, high, arr);
        }
        return  c;
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i = 0; i < n; i++) arr[i] = sc.nextInt();
        System.out.print(recursion(0, n-1, arr));
    }
}
