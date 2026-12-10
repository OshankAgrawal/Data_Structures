import java.util.Scanner;
import java.util.Stack;

public class validExpression {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String str=obj.nextLine();
        System.out.println(Solution.valid(str));
        System.out.println(SolutionB.valid(str));
        obj.close();
    }
}
class Solution{
    public static boolean valid(String s){
        Stack<Character> stack=new Stack<>();
        for(char ch:s.toCharArray()){
            if(ch=='(' || ch=='{' || ch=='['){
                stack.push(ch);
            }else{
                if(!(stack.isEmpty()) && ((stack.peek()=='(' && ch==')') || (stack.peek()=='{' && ch=='}') || (stack.peek()=='[' && ch==']'))){
                    stack.pop();
                }else{
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}
class SolutionB{
    public static boolean valid(String s){
        int count1=0,count2=0,count3=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='(')
                count1++;
            else if(s.charAt(i)=='{')
                count2++;
            else if(s.charAt(i)=='[')
                count3++;
            else{
                if(!(count1==0 && count2==0 && count3==0)){
                    if(s.charAt(i)==')')
                        count1--;
                    else if(s.charAt(i)=='}')
                        count2--;
                    else if(s.charAt(i)==']')
                        count3--;
                }else
                    return false;
            }
        }
        if(count1==0 && count2==0 && count3==0)
            return true;
        else
            return false;
    }
}