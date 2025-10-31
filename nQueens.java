import java.util.*;
public class nQueens {
    public static boolean check(int row, int col, List<String> temp, int n)
    {
        int r = row;
        int c = col;
        while(r >= 0 && c >= 0)
        {
            if(temp.get(r--).charAt(c--) == 'Q') return false;
        }
        r = row;
        c = col;
        while(c >= 0)
        {
            if(temp.get(r).charAt(c--) == 'Q') return false;
        }
        r = row;
        c = col;
        while(r < n && c >= 0)
        {
            if(temp.get(r++).charAt(c--) == 'Q') return false;
        }
        return true;

    }
    public static void rec(List<String> temp, List<List<String>> ans, int col, int n)
    {
        if(col == n)
        {
            ans.add(new ArrayList(temp));
            return;
        }
        for(int row = 0; row < n; row++)
        {
            if(check(row, col, temp, n))
            {
                String str = temp.get(row);
                char arr[] = str.toCharArray();
                arr[col] = 'Q';
                String str1 = new String(arr);
                temp.set(row, str1);
                rec(temp, ans, col+1, n);
                arr[col] = '.';
                String str2 = new String(arr);
                temp.set(row, str2);
            }
        }
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<List<String>> ans = new ArrayList<>();
        List<String> temp = new ArrayList<>();
        String str = "";
        for(int i = 0; i < n ;i++)  str +='.';
        for(int i = 0 ; i < n; i++) temp.add(str);
        rec(temp, ans, 0, n);
        System.out.print(ans);
    }
}
