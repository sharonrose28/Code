import java.util.*;
public class mergeSort {
    public static int merge(int low,int mid, int high, int[] arr)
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
                c += mid - l + 1;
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
        return c;
    }
    public static int recursion(int low, int high, int[] arr)
    {
        int c = 0;
        if(low < high)
        {
        int mid = (low + high) / 2;
        c += recursion(low, mid, arr);
        c += recursion(mid+1, high, arr);
        c += merge(low, mid, high, arr);
        }
        return c;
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
    System.out.print(recursion(0, n-1, arr));
    /*for(int i = 0; i < n; i++)
    {
        System.out.print(arr[i] + " ");
    }*/
   } 
}
