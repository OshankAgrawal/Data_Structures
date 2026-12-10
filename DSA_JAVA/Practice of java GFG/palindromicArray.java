import java.util.Scanner;
public class palindromicArray {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String input=obj.nextLine();
        String inputArray[]=input.split(" ");
        int array[]=new int[inputArray.length];
        for(int i=0;i<inputArray.length;i++){
            array[i]=Integer.parseInt(inputArray[i]);
        }
        boolean flag=Solution.checkPalindrome(array);
        if(flag){
            System.out.println("Array is palindrome.");
        }else{
            System.out.println("Array is not palindrome.");
        }
        obj.close();
    }
}
class Solution{
    public static boolean checkPalindrome(int arr[]){
        boolean ans=false;
        for(int i=0;i<arr.length;i++){
            int newNum=0,rem,orgNum=arr[i],num=orgNum;
            while(num!=0){
                rem=num%10;
                newNum=(newNum*10)+rem;
                num=num/10;
            }
            if(orgNum==newNum){
                ans=true;
            }else{
                ans=false;
                break;
            }
        }
        return ans;
    }
}