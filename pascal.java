import java.util.*;
public class pascal {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<List<Integer>> ans = new ArrayList<>();
        for(int i = 1; i <= n; i++)
        {
            List<Integer> temp = new ArrayList<>();
            temp.add(1);
            int val = 1;
            for(int j = 1; j < i; j++)
            {
                val *=(i - j);
                val /= j;
                temp.add(val);
            }
            ans.add(temp);
        }
        System.out.print(ans);
    }
}
