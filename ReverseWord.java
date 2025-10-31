import java.util.*;
public class ReverseWord {
    
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        String words = "I love programming";
        Stack <String> st = new Stack<>();
        String str = "";
        for(int i = 0; i < words.length(); i++)
        {
            if(words.charAt(i)!=' ')str += words.charAt(i);
            else 
            {
                st.push(str);
                str = "";
            }
        }
        st.push(str);
        String ans = "";
        while(!st.isEmpty())
        {
            ans += st.pop();
            ans += " ";
        }
        System.out.print(ans);
        
    }
}
