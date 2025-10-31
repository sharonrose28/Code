import java.util.*;
public class IntegerToRoman {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        StringBuilder ans = new StringBuilder();
        int numbers[] = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String roman[] = {"M","CM", "D","CD", "C","XC","L","XL","X","IX","V","IV","I"};
        for(int i = 0; i < numbers.length; i++)
        {
            while(numbers[i] <= num)
            {
                ans.append(roman[i]);
                num -= numbers[i];
            }
        }
        System.out.print(ans);
    }
}
