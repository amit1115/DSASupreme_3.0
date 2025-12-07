import java.util.*;

public class ReplaceChar {
    
    // tc = o(n)
    // sc = o(1)
    public static void replaceCharacter(char[] arr, char originalChar, char newChar)
    {
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i] == originalChar)
            {
                arr[i] = newChar;
            }
        }
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the characters :");
        String input = scn.nextLine();
        char[] chararr = input.toCharArray();

        replaceCharacter(chararr, '@', ' ');

        System.out.println(chararr);
        scn.close();
    }
}
