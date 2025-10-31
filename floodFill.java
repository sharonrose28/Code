import java.util.*;
public class floodFill {
    public static void dfs(int row, int col, int orgColour, int colour, int[][] arr)
    {
        int n = arr.length;
        int m = arr[0].length;
        int [] dpRow = {0, -1, 0, 1};
        int [] dpCol = {-1, 0, 1, 0};
        for(int i = 0; i < 4; i++)
        {
            int r = dpRow[i] + row;
            int c = dpCol[i] + col;
            if(r >= 0 && r < n && c >= 0 && c < m && arr[r][c] == orgColour)
            {
                arr[r][c] = colour;
                dfs(r, c, orgColour, colour, arr);
            }
        }
    }
    public static void main(String args[])
    {
        
       int arr[][]= { 
       { 1, 1, 1},
       { 1, 1, 0}, 
       { 1, 1, 0,}};
       int sr = 1, sc = 1;
       int colour = 2;
       int c = 0;
       int orgColour = arr[sr][sc];
       arr[sr][sc] = colour;
       dfs(sr, sc, orgColour, colour, arr);
       for(int i = 0; i < arr.length; i++)
       {
        for(int j = 0; j < arr[0].length; j++)
        {
            System.out.print(arr[i][j] + " ");
        }
        System.out.println();
       }

    }
}
