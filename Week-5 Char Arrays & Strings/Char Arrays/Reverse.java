import java.util.*;

// sc = o(n)
// tc = o(1)

public class Reverse {

    public static void revereCharArr(char[] arr)
    {
        int i=0;
        int j=arr.length-1;
        char temp;
        while(i <= j)
        {
            temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter elements for char array : ");
        String input = scn.nextLine();
        char[] arr = input.toCharArray();

        System.out.println(arr);

        revereCharArr(arr);

        System.out.println(arr);
        scn.close();
    }
}
