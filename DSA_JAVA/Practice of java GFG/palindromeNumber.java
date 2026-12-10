import java.util.Scanner;
import java.lang.Math;
public class palindromeNumber {
    public static void checkPalindrome(int orgNum){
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
            System.out.println("Entered number is palindrome number.");
        } else{
            System.out.println("Entered number is not palindrome number.");
        }
    }
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        // Input the number
        System.out.print("Enter any one number....");
        int orgNum=obj.nextInt();
        // Calling the function
        checkPalindrome(orgNum);
        // Close the object instant
        obj.close();
    }
}
