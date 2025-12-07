import java.util.*;
class NearestMultipleOf10{
    public static String roundToNearest(String str) {
        try
        {
            long num = Long.parseLong(str);
            long lastDigit = num % 10;
        
            if(lastDigit <= 5)
            {
                num = num - lastDigit;
            }else if(num % 10 > 5)
            {
                num = num + (10 - lastDigit);
            }
            
            return String.valueOf(num);
        }catch(NumberFormatException e)
        {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        String str = scn.next();
        String ans = roundToNearest(str);
        System.out.println("Nearset multiple is : " + ans);
        scn.close();
    }
}