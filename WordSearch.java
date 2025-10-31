import java.util.*;
public class WordSearch {
    public static boolean search(int i, int j, char[][] arr, int c, String str )
    {
        int n = arr.length;
        int m = arr[0].length;
        if(c == str.length() ) return true;
        if(i < 0 || i >= n || j < 0 || j >=m || arr[i][j] == '.' || arr[i][j] != str.charAt(c)) return false;
        boolean ans = search(i+1, j, arr, c+1, str) ||search(i-1, j, arr, c+1, str) ||  
        search(i, j+1, arr, c+1, str) || search(i, j-1, arr, c+1, str);
        return ans;
    }
    public static void main(String args[])
    {
        char [][] arr= {
            {'A', 'S', 'G', 'L'},
            {'N', 'T', 'X', 'P'},
            {'Z','W', 'T','Q'},
            {'O','R','S','B'}
        };
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        for(int i = 0; i < arr.length; i++)
        {
            for(int j = 0; j < arr[0].length; j++)
            {
                if(arr[i][j] == str.charAt(0))
                {
                    if(search(i, j, arr, 0, str))
                    {
                        System.out.print("Found");
                        break;
                    } 

                }
            }
        }
    }
}
