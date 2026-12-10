import java.util.Scanner;
import java.lang.Math;
public class palindromeArrayDigit {
    public static boolean checkPalindrome(int orgNum){
        int num=orgNum,count=0;
        double newNum=0;
        // Count the digit of number
        while(num!=0){
            num=num/10;
            count++;
        }
        //  Create an array to store the digit of number
        int digit[]=new int[count];
        num=orgNum;
        // Extract the digit from the number and store them in the array
        for(int i=0;i<count;i++){
            digit[i]=num%10;
            num=num/10;
        }
        // Calculate the new number using the digits stored in the array
        for(int i=0;i<count;i++){
            newNum=newNum+digit[i]*(Math.pow(10,count-i-1));
        }
        // Checking the original number and new Number are equal or not
        if(newNum==orgNum){
            return true;
        } else{
            return false;
        }
    }
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        // Input the size of array
        System.out.print("Enter the size of array....");
        int size=obj.nextInt();
        // Creating the array of numbers
        int numArray[]=new int[size];
        // Fill the array with the numbers
        for(int i=0;i<size;i++){
            System.out.print("Enter the "+(i+1)+" number of the array...");
            numArray[i]=obj.nextInt();
        }
        // Printing the array
        System.out.print("Array is..  ");
        for(int i=0;i<size;i++){
            System.out.print(numArray[i]+"  ");
        }
        System.out.println();
        boolean flag=true;
        // Method 1 Calling user defined function
        // Calling the function to check the array numbers are palindrome or not
        // for(int i=0;i<size;i++){
        //     flag=checkPalindrome(numArray[i]);
        //     if(flag){
        //         continue;
        //     } else{
        //         break;
        //     }
        // }
        // Method 2 Calling user defined function calling method is change
        for(int i=0;i<numArray.length;i++){
            if(!checkPalindrome(numArray[i])){
                flag=false;
            }
        }
        flag=true;
        // final output of the code
        if(flag){
            System.out.println("All the elements of array is palindrome.");
        } else{
            System.out.println("All the elements of array is not palindrome.");
        }
        // close the object instance
        obj.close();
    }
}
