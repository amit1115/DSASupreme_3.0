import java.util.*;

// tc = o(n)
// sc = o(1)

public class charArrayLength
{
    public static int getLength(char[] arr)
    {
        int count = 0;
        int index = 0;

        // FIRST APPROACH =========================================
        // while(count < arr.length && arr[index] != '\u0000')
        // {
        //     count++;
        //     index++;
        // }

        // SECOND APPROACH ========================================
        for(char c : arr)
        {
            if(c == '\u0000')
            {
                break;
            }
            count++;
        }

        return count;

        // THIRD APPROACH  (just return length of the array using lenght function)
        // return arr.length;
    }


    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the characters :");
        String input = scn.nextLine();
        char[] chararr = input.toCharArray();

        int length = getLength(chararr);

        System.out.println("Length of you Character Array is : " + length);
        scn.close();
    }
}