import java.util.*;
public class setZero {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        ArrayList<ArrayList<Integer>> matrix = new ArrayList<>();
        matrix.add(new ArrayList<>(Arrays.asList(0, 1, 1)));
        matrix.add(new ArrayList<>(Arrays.asList(1, 1, 1)));
        matrix.add(new ArrayList<>(Arrays.asList(1, 1, 1)));
        int n = matrix.size();
        int colo = 0;
        for(int i = 0; i < n; i++)
        {
            for(int j = 0; j < n; j ++)
            {
                if(matrix.get(i).get(j) == 0)
                {
                    matrix.get(i).set(0, 0);
                    if(j == 0) colo = 1;
                    else matrix.get(0).set(j, 0);
                } 
            }
        }
        for(int i = 1; i < n; i++)
        {
            for(int j = 1; j < n; j++)
            {
                if(matrix.get(i).get(j) != 0)
                {
                    if(matrix.get(i).get(0) == 0 || matrix.get(0).get(j) == 0) 
                    matrix.get(i).set(j, 0);
                }
            }
        }
        if(matrix.get(0).get(0) == 0)
        {
            for(int i = 0; i < n; i++)
            {
                matrix.get(0).set(i, 0);
            }
        }
        if(colo == 1)
        {
            for(int i = 0; i < n; i++)
            {
                matrix.get(i).set(0, 0);
            }
        }
        for(int i = 0; i < n; i++)
        {
            for(int j = 0; j < n; j++)
            {
                System.out.print(matrix.get(i).get(j));
            }
            System.out.println();
        }
        
    }
}
