import java.util.Scanner;

public class changeCase {

    public static void lowerToUpper(char[] arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            char ch = arr[i];
            // we have to check range here because The spaces are not in the range of lowercase alphabetic 
            // characters ('a' to 'z'), so the operation converts spaces and any other non-lowercase-alphabetic 
            // characters into other characters, which may not be spaces or valid letters. 
            // input - "my name is amit"  output = 'MYNAMEISAMIT'
            // **** it also checks if a char is lowercase then only convert it not the uppercase chars
            if (ch >= 'a' && ch <= 'z')
            {
                ch = (char) (ch - 'a' + 'A');
            }
            arr[i] = ch;
        }

        // alternate approach ===================================
        // for(int i=0;i<arr.length;i++)
        // {
        //     char ch = arr[i];
        //     ch = Character.toUpperCase(ch);
        //     arr[i] = ch;
        // }
    }

    public static void upperToLower(char[] arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            char ch = arr[i];
            if (ch >= 'A' && ch <= 'Z')
            {
                ch = (char) (ch - 'A' + 'a');
            }
            arr[i] = ch;
        }

        // alternate approach ==================================
        // for(int i=0;i<arr.length;i++)
        // {
        //     char ch = arr[i];
        //     ch = Character.toLowerCase(ch);
        //     arr[i] = ch;
        // }
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the characters :");
        String input = scn.nextLine();
        char[] chararr = input.toCharArray();

        lowerToUpper(chararr);
        //upperToLower(chararr);

        System.out.println(chararr);
        scn.close();
    }
}
