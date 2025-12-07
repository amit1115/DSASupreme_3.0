import java.util.Scanner;

// no complete giving wrong ans
public class smallestSubstr {
    public static String smallestSubstring(String str, int k) {
        // code here
        if(str.length() == 1) return str;
        
        int startIdx = -1;
        int currIdx = -1;
        String smallestSubstring = "";
        int ans = Integer.MAX_VALUE;
        for(int i=0;i<str.length()-k;i++)
        {
            String substr = str.substring(i,i+k);
            int asciiSum = 0;
            for(int j=0;j<substr.length();j++)
            {
                asciiSum += (int)substr.charAt(j);
            }
            
            if (asciiSum < ans) {
                ans = asciiSum;
                smallestSubstring = substr;
                startIdx = currIdx;
            }
            // else if(asciiSum == ans)
            // {
            //     return smallestSubstring;
            // }
            currIdx++;
        }
        return smallestSubstring;
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        String str = "wtzdzmiaswkejai";
        int k = 12;
        String ans = smallestSubstring(str, k);
        System.out.println(ans);
        scn.close();
    }
}
