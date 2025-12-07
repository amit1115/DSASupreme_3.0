import java.util.*;

public class subsequence {

    public static void printSubsequence(String str, int i, String output, ArrayList<String> ans)
    {
        // base case
        if(i == str.length())
        {
            //System.out.println(output);
            ans.add(output);    
            return;
        }

        // ek case mera - to find the character at each index 
        char ch = str.charAt(i);
        
        // baaki recursion ka
        printSubsequence(str, i+1, output+ch, ans);
        printSubsequence(str, i+1, output, ans);
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter the string : ");
        String str = scn.nextLine();
        int index = 0;   // to iterate over string
        String output= "";
        ArrayList<String> ans = new ArrayList<>();
        printSubsequence(str,index,output,ans);
        for(String a : ans)
        {
            System.out.println(a);
        }
        scn.close();
    }
}
