import java.util.Scanner;

public class twoSum {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int n=obj.nextInt();
        int t=obj.nextInt();
        obj.nextLine();
        String input=obj.nextLine();
        String inputArray[]=input.split(" ");
        int arr[]=new int[inputArray.length];
        for(int i=0;i<inputArray.length;i++){
            arr[i]=Integer.parseInt(inputArray[i]);
        }
        System.out.println(Solution.read(n, arr, t));
    }
}
class Solution {
    public static String read(int n, int []book, int target){
        // Write your code here.
        String ans="NO";
        for(int i=0;i<book.length-1;i++){
            int num=book[i];
            if(num+book[i+1] == target){
                ans="YES";
                break;
            }
        }
        return ans;
    }
}
class Solution2{
    public static String read(int n,int book[],int t){
        String ans="NO";
        for(int i=0;i<book.length-1;i++){
            int num=book[i];
            if(num+book[i+1] == t){
                ans="YES";
                break;
            }else{
                int rem=t-(num+book[i+1]);
                for(int j=0)
            }
        }
        return ans;
    }
}