package MegaClass;

public class TwosCompliment {
    public static int[] findTwosComp(int[] arr)
    {
        // finding 1's compliment
        for(int i=0;i<arr.length;i++)
        {
            arr[i] = arr[i] ^ 1;
        }

        // finding 2's compliment by adding +1, here 1 is stored in carry
        int carry = 1;

        // taking a new array of +1 length bcoz after finding 2's comp carry 
        // may not be zero, which we need to add in front.
        int[] compArr = new int[arr.length+1];
        for(int i=arr.length-1;i>=0;i--)
        {
            int sum = arr[i] + carry;
            compArr[i+1] = sum%2;
            carry = sum/2;
             
            // optimization - when carry started becoming zero then we are sure 
            // that next bits will remain same, so break
            if(carry == 0) break;
        }

        // setting the first bit/array index, if in the last carry is not zero
        if(carry != 0)
        {
            compArr[0] = carry;
        }

        return compArr;
    }

    public static void main(String[] args) {
        int[] arr = {1,0,1,0,0};
        int[] twosComp = findTwosComp(arr);
        System.out.print("Two's compliment is : ");
        for(int i=0;i<twosComp.length;i++)
        {
            System.out.print(twosComp[i] + " ");
        }
    }
}
