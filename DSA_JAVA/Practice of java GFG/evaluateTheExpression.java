import java.util.Scanner;
// Given a number n, find the value of below expression:
// f(n-1)*f(n+1) - f(n)*f(n)    where f(n) is nth Fibonacci. 
public class evaluateTheExpression {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int n=obj.nextInt();
        int value=Solution.answer(n);
        System.out.println(value);
    }
}
class Solution{
    public static int answer(int n){
        int answer=function(n-1)*function(n+1)-function(n)*function(n);
        return answer;
    }
    public static int function(int n){
        if(n>2){
            return function(n-2)+function(n-1);
        } return 1;
    }
}