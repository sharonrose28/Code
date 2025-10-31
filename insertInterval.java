import java.util.*;
public class insertInterval {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        List <List<Integer>> arr = new ArrayList<>();
        List <List<Integer>> ans = new ArrayList<>();
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) 
        {
            List<Integer> temp = new ArrayList<>();
            int x = sc.nextInt();
            int y = sc.nextInt();
            temp.add(x);
            temp.add(y);
            arr.add(temp);
        }
        int newInterval[] = new int [2];
        for(int i = 0; i < 2; i++) newInterval[i] = sc.nextInt();
        for(int i = 0; i < n; i++)
        {
            if(arr.get(i).get(0) > newInterval[1])
            {
                ans.add(Arrays.asList(newInterval[0], newInterval[1]));
                newInterval[0] = arr.get(i).get(0);
                newInterval[1] = arr.get(i).get(1);
            }
            else if(arr.get(i).get(1) < newInterval[0])
            {
                ans.add(Arrays.asList(arr.get(i).get(0), arr.get(i).get(1)));
            }
            else
            {
                newInterval[0] = Math.min(arr.get(i).get(0), newInterval[0]);
                newInterval[1] = Math.max(arr.get(i).get(1), newInterval[1]);
            }
        }
        ans.add(Arrays.asList(newInterval[0], newInterval[1]));
        System.out.print(ans);
    }
}
