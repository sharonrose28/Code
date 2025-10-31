import java.util.*;
public class Island {
    public static void dfs(int row, int col, int[][] arr)
    {
        arr[row][col] = 0;
        int n = arr.length;
        int m = arr[0].length;
        int [] dpRow = {0, -1, 0, 1};
        int [] dpCol = {-1, 0, 1, 0};
        for(int i = 0; i < 4; i++)
        {
            int r = dpRow[i] + row;
            int c = dpCol[i] + col;
            if(r >= 0 && r < n && c >= 0 && c < m && arr[r][c] == 1)
            {
                dfs(r, c, arr);
            }
        }
    }
    public static void main(String args[])
    {
        
       int arr[][]= { 
       { 1, 1, 1, 0, 1},
       { 1, 0, 0, 0, 0}, 
       { 1, 1, 1, 0, 1}, 
       { 0, 0, 0, 1, 1} };

       int c = 0;
       for(int i = 0; i < arr.length; i++)
       {
        for(int j = 0; j < arr[0].length; j++)
        {
            
            if(arr[i][j] == 1)
            {
                c++;
                dfs(i, j, arr);
            }
        }
       }
       System.out.print(c);
    }
}
