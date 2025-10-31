import java.util.*;
public class RomanToInteger {
   public static void main(String args[])
   {
    Map <Character, Integer> mp  = new HashMap<>();
    mp.put('I',1);
    mp.put('V',5);
    mp.put('X',10);
    mp.put('L',50);
    mp.put('C',100);
    mp.put('D',500);
    mp.put('M',1000);
    String Roman = "MCMXCIV";
    int n = Roman.length();
    int ans = 0;
    for(int i = 0; i < n - 1; i++)
    {
        if(mp.get(Roman.charAt(i)) < mp.get(Roman.charAt(i+1))) ans -= mp.get(Roman.charAt(i));
        else ans += mp.get(Roman.charAt(i));
    }
    ans += mp.get(Roman.charAt(n - 1));
    System.out.print(ans);
   } 
}
