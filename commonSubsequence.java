import java.util.*;
public class commonSubsequence {
    public static int recursion(int ind1, int ind2, String str1, String str2, int[][] dp)
    {
        if(ind1 < 0  || ind2 < 0 ) return 0;
        if(dp[ind1][ind2] != -1) return dp[ind1][ind2];
        if(str1.charAt(ind1) == str2.charAt(ind2))
        {
            dp[ind1][ind2] = 1 + recursion(ind1 -1, ind2 - 1, str1, str2, dp);
        }
        else
        {
            dp[ind1][ind2] = 0 + Math.max(recursion(ind1 -1, ind2, str1, str2, dp),  recursion(ind1, ind2 - 1, str1, str2, dp));

        }   return dp[ind1][ind2];
        
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        String str1 = sc.nextLine();
        String str2 = sc.nextLine();
        int n1 = str1.length(), n2 = str2.length();
        int [][] dp = new int[n1][n2];
        for(int[] row : dp) Arrays.fill(row, -1);
        System.out.print(recursion(n1 - 1, n2 -1, str1, str2, dp));
    }
}
