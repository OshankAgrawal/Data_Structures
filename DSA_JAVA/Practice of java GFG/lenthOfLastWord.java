import java.util.Scanner;

public class lenthOfLastWord {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String s=obj.nextLine();
        System.out.println(Solution.findLength(s));
        obj.close();
    }
}
class Solution{
    public static int findLength(String s){
        String arr[]=s.split(" ");
        return arr[arr.length-1].length();
    }
}