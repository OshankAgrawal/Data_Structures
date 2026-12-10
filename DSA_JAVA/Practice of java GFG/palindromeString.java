import java.util.Scanner;
public class palindromeString {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        int result=Solution.isPalindrome(str);
        if(result==1){
            System.out.println("String is Palindrome.");
        }else{
            System.out.println("String is not the Palindrome.");
        }
        int result2=Solution2.isPalindrome(str);
        if(result2==1){
            System.out.println("String is Palindrome.");
        }else{
            System.out.println("String is not the Palindrome.");
        }
        sc.close();
    }
}
class Solution{
    public static int isPalindrome(String s){
        int ans=0;
        String revStr="";
        for(int i=s.length()-1;i>=0;i--){
            revStr=revStr+s.charAt(i);
        }
        if(s.equals(revStr)){
            ans=1;
        }
        return ans;
    }
}
class Solution2{
    public static int isPalindrome(String s){
        int ans=0;
        int i=0,j=s.length()-1;
        for(i=0;i<s.length()/2;i++){
            if(s.charAt(i)==s.charAt(j)){
                ans=1;
            }else{
                ans=0;
                break;
            }
            j=j-1;
        }
        return ans;
    }
}
