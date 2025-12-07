package Assignment;

import java.util.*;

// Leetcode 273
// tc = o(logn) base 10
// sc = o(logn) base 10
public class IntegerToWords {
    public static String numberToWords(int num) {
        int[] nums = {(int)1e9,(int)1e6,1000,100,90,80,70,60,50,40,30,20,19,18,17,16,15,14,13,12,11,10,9,8,7,6,5,4,3,2,1};
        String[] words = {"Billion","Million","Thousand","Hundred","Ninety","Eighty","Seventy","Sixty","Fifty","Forty","Thirty","Twenty","Nineteen","Eighteen","Seventeen","Sixteen","Fifteen","Fourteen","Thirteen","Twelve","Eleven","Ten","Nine","Eight","Seven","Six","Five","Four","Three","Two","One"};

        if(num == 0) {
            return "Zero";
        }

        StringBuilder word = new StringBuilder();
        word = solve(num, nums, words);
        return word.toString();
    }

    public static StringBuilder solve(int num, int[] nums, String[] words) {
        if(num == 0) {
            return new StringBuilder();
        }
        int idx = 0;
        for(int i=0; i<nums.length; i++) {
            if(num >= nums[i]) {
                idx = i;
                break;
            }
        }
        StringBuilder prefix = new StringBuilder();
        StringBuilder curr = new StringBuilder(words[idx]);
        StringBuilder suffix = new StringBuilder();
        if(num >= 100) {
            prefix = solve(num/nums[idx], nums, words);
            if(prefix.length() != 0) {
                prefix.append(" ");
            }
        }
        if(num%nums[idx] != 0) {
            curr.append(" ");
            suffix = solve(num%nums[idx], nums, words);
        }
        StringBuilder word = new StringBuilder();
        if(prefix.length() != 0) {
            word.append(prefix);
        }
        word.append(curr);
        if(suffix.length() != 0) {
            word.append(suffix);
        }
        return word;
    }


    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter the number :");
        int num = scn.nextInt();
        String ans = numberToWords(num);
        System.out.println("Word is : " + ans);
        scn.close();
    }
}
