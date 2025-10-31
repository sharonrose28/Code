import java.util.*;
public class GroupAnagram {
    public static void main(String args[])
    {
        String anagram[] = {"act", "god", "cat", "dog", "tac"};
        Map <String, List<String> > mp = new HashMap<>();

        for(String word : anagram)
        {
            String oldWord = word;
            char [] arr = oldWord.toCharArray();
            Arrays.sort(arr);
            String newWord = new String(arr);
            if(mp.containsKey(newWord))
            {
                mp.get(newWord).add(oldWord);
            }
            else
            {
                List <String> temp = new ArrayList<>();
                temp.add(oldWord);
                mp.put(newWord, temp);
            }

        }
        List <String > ans = mp.values();
        System.out.print(ans);
    }
}
