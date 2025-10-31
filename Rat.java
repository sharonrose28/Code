import java.util.*;

public class Rat {
    // Helper method to find all possible paths
    public void path(int i, int j, ArrayList<ArrayList<Integer>> mat, String str, ArrayList<String> ans) {
        int n = mat.size(); // Number of rows
        int m = mat.get(0).size(); // Number of columns
        
        // If we reach the destination (bottom-right corner)
        if (i == n - 1 && j == m - 1) {
            ans.add(str);
            return;
        }
        
        // If the current cell is out of bounds or blocked
        if (i < 0 || i >= n || j < 0 || j >= m || mat.get(i).get(j) == 0) {
            return;
        }
        
        // Mark the current cell as visited
        mat.get(i).set(j, 0); // Mark as blocked to avoid cycles
        
        // Explore all possible directions (Down, Right, Up, Left)
        path(i + 1, j, mat, str + 'D', ans); // Down
        path(i, j + 1, mat, str + 'R', ans); // Right
        path(i - 1, j, mat, str + 'U', ans); // Up
        path(i, j - 1, mat, str + 'L', ans); // Left
        
        // Unmark the current cell (backtrack)
        mat.get(i).set(j, 1); // Unmark
    }

    // Function to find all possible paths
    public ArrayList<String> findPath(ArrayList<ArrayList<Integer>> mat) {
        ArrayList<String> ans = new ArrayList<>();
        
        // Start the pathfinding from the top-left corner (0,0)
            path(0, 0, mat, "", ans);        
        return ans;
    }

    public static void main(String[] args) {
        // Default Input (for testing)
        String input = "[[1, 0, 0, 0], [1, 1, 0, 1], [1, 1, 0, 0], [0, 1, 1, 1]]";

        // Replace ][ with ],[
        input = input.replace("][", "],[");

        ArrayList<ArrayList<Integer>> mat = new ArrayList<>();
        String[] rows = input.split("],\\s*\\[");

        for (String row : rows) {
            row = row.replaceAll("[\\[\\]]", ""); // Remove any surrounding brackets
            ArrayList<Integer> intRow = new ArrayList<>();
            for (String num : row.split(",")) {
                intRow.add(Integer.parseInt(num.trim()));
            }
            mat.add(intRow);
        }

        // Create an instance of the Rat class and find paths
        Rat obj = new Rat();
        ArrayList<String> result = obj.findPath(mat);

        // Print the result
        if (result.isEmpty()) {
            System.out.println("[]");
        } else {
            for (String res : result) {
                System.out.print(res + " ");
            }
            System.out.println();
        }
        System.out.println("~");
    }
}
