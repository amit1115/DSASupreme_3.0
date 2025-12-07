import java.util.Scanner;

// tc = o(n)
// sc = o(1)

// when checking for palindrome if character case mistaches then also it will not be a plindrome
public class Palindrome {

    public static boolean isPalindrome(char[] arr)
    {
        int i=0;
        int j=arr.length-1;
        while(i<=j)
        {
            if(arr[i] == arr[j])
            {
                i++;
                j--;
            }
            else{
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter elements for char array : ");
        String input = scn.nextLine();
        char[] arr = input.toCharArray();

        System.out.println(isPalindrome(arr));
        scn.close();
    }
}
