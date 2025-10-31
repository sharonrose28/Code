import java.util.*;
public class mergeInterval{
   public static void main(String args[])
   {
        Scanner sc = new Scanner(System.in);
        List <List<Integer>> ans = new ArrayList<>();
        int n = sc.nextInt();
        int [][] arr = new int[n][2];
        for (int i = 0; i < n; i++) 
        {
            arr[i][0] = sc.nextInt();
            arr[i][1] = sc.nextInt();
        }
        Arrays.sort(arr, (a,b) -> a[0] - b[0]);
        for(int i = 0; i < n ; i++)
        {
            if(ans.isEmpty() || ans.get(ans.size()-1).get(1) < arr[i][0])
            {
                ans.add(Arrays.asList(arr[i][0], arr[i][1]));
            }
            else ans.get(ans.size()-1).set(1, Math.max(ans.get(ans.size()-1).get(1), arr[i][1]));
        }
        System.out.print(ans);
   } 
}
