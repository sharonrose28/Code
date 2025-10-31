import java.util.*;
public class MedianOfTwoSortedArrays
{
    public static void main(String args[])
    {
        int arr1[] = {2,4,6};
        int arr2[] = {1,3,5};
        int n1 = arr1.length;
        int n2 = arr2.length;
        int n = n1 + n2;
        int low = 0, high = n1;
        int left = (n1 + n2 + 1) / 2;
        double ans = 0;
        while(low < high)
        {
            int mid1 = (low + high) / 2;
            int mid2 = left - mid1;

            int l1 = mid1 > 0 ? arr1[mid1 - 1] : Integer.MIN_VALUE;
            int l2 = mid2 > 0 ? arr2[mid2 - 1] : Integer.MIN_VALUE;
            int r1 = mid1 < n ? arr1[mid1] : Integer.MAX_VALUE;
            int r2 = mid2 < n ? arr2[mid2] : Integer.MAX_VALUE;

            if(l1 <= r2 && l2 <= r1) 
            {
                if(n%2 == 1) ans = Math.max(l1, l2);
                else ans = ((double)(Math.max(l1,l2) + Math.min(r1,r2))) / 2.0;
                break;
            }
            else if(l1 > r2) high = mid1 - 1;
            else low = mid1 + 1;

        }
        System.out.print(ans);
    }
}