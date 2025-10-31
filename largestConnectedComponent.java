import java.util.*;
public class largestConnectedComponent{
    
    public static void find(int i, int j, int[][] arr, int curr, int[][] vis, int[] count)
    {
        int n = arr.length;
        int m = arr[0].length;
        count[0] = count[0] + 1;
        vis[i][j] = 1;
        int row[] = {0, 1, -1, 0};
        int col[] = {-1, 0, 0, 1};
        for(int ind = 0; ind < 4; ind++)
        {
            int r = row[ind] + i;
            int c = col[ind] + j;
            if(r >= 0 && r < n && c >= 0 && c < m && vis[r][c] == 0 && arr[r][c] == curr)
            {
                find(r, c, arr, arr[r][c], vis, count);
            }
        }
    }
    public static void main(String args[])
    {
        int input[][] = {{1, 4, 4, 4, 4, 3, 3, 1},
                     {2, 1, 1, 4, 3, 3, 1, 1},
                     {3, 2, 1, 1, 2, 3, 2, 1},
                     {3, 3, 2, 1, 2, 2, 2, 2},
                     {3, 1, 3, 1, 1, 4, 4, 4},
                     {1, 1, 3, 1, 1, 1, 4, 4}};
        int n = input.length;
        int m = input[0].length;
        int vis [][] = new int[n][m];
        int max = 0;
        int c[] = new int[1];
        for(int i = 0; i < n; i++)
        {
            for(int j = 0; j < m; j++)
            {
                c[0] = 0;
                if(vis[i][j] == 0)  find(i, j, input, input[i][j], vis,c);
                if(max < c[0]) max = c[0];
            }
        }
        System.out.print(max);
    }
}
