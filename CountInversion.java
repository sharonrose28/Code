import java.util.*;
public class CountInversion {
    public static int merge(int low, int mid, int high, int[] arr)
    {
        int temp[] = new int[high - low + 1];
        int l = low;
        int h = mid + 1;
        int k = 0,c = 0;
        while(l <= mid && h <= high)
        {
            if(arr[l] <= arr[h])
            {
                temp[k++] = arr[l++];
            }
            else
            {
                temp[k++] = arr[h++];
                c += (mid - l + 1);
            }
        }
        while(l <= mid) temp[k++] = arr[l++];
        while(h <= high) temp[k++] = arr[h++];
        for(int i = low, j = 0; i <= high; i++, j++)
        arr[i] = temp[j];
        return c;

    }
    public static int recursion(int low, int high, int[] arr)
    {
        int c = 0;
        if(low < high)
        {
            int mid = (low + high) / 2;
            c += recursion(low, mid, arr);
            c += recursion(mid + 1, high, arr);
            c += merge(low, mid, high, arr);
        }
        return c;
    }
    public static void main(String args[])
    {

        Scanner sc = new Scanner(System.in);
        int arr[] = {2, 3, 7, 1, 3, 5};
        int n = arr.length;
        System.out.print(recursion(0, n-1, arr));
    }
}
