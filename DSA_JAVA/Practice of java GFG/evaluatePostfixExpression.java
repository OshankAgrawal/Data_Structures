import java.util.Scanner;
import java.util.Stack;

public class evaluatePostfixExpression {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int t=obj.nextInt();
        obj.nextLine();
        while(t-->0){
            String input=obj.nextLine();
            String inputArray[]=input.split(" ");
            System.out.println(Solution1.evaluation(inputArray));
        }
    }
}
class Solution{
    public static int evaluation(String arr[]){
        int ans=0;
        int operand1,operand2;
        Stack<Integer> stack=new Stack<>();
        for(String s : arr){
            if(s.equals("+") || s.equals("-") || s.equals("*") || s.equals("/")){
                operand2=stack.pop();
                operand1=stack.pop();
                switch(s){
                    case "+":{
                        ans=operand1+operand2;
                        stack.push(ans);
                        break;
                    }
                    case "-":{
                        ans=operand1-operand2;
                        stack.push(ans);
                        break;
                    }
                    case "*":{
                        ans=operand1*operand2;
                        stack.push(ans);
                        break;
                    }
                    case "/":{
                        ans=operand1/operand2;
                        stack.push(ans);
                        break;
                    }
                }
            }else{
                stack.push(Integer.parseInt(s));
            }
        }
        int finalAns=stack.pop();
        return finalAns;
    }
}
class Solution1 {
    static final int MOD = 1000000007;

    // Helper method to find modular inverse
    public static int modularInverse(int a, int mod) {
        return modularExponentiation(a, mod - 2, mod);
    }

    // Helper method to calculate (base^exp) % mod using fast exponentiation
    public static int modularExponentiation(int base, int exp, int mod) {
        long result = 1;
        long power = base;
        while (exp > 0) {
            if ((exp & 1) == 1) {
                result = (result * power) % mod;
            }
            power = (power * power) % mod;
            exp >>= 1;
        }
        return (int) result;
    }

    public static int evaluation(String[] arr) {
        Stack<Integer> stack = new Stack<>();
        for (String s : arr) {
            if (s.equals("+") || s.equals("-") || s.equals("*") || s.equals("/")) {
                int operand2 = stack.pop();
                int operand1 = stack.pop();
                int ans = 0;

                switch (s) {
                    case "+":
                        ans = (operand1 + operand2) % MOD;
                        break;
                    case "-":
                        ans = (operand1 - operand2 + MOD) % MOD; // Avoid negative modulo
                        break;
                    case "*":
                        ans = (int) ((1L * operand1 * operand2) % MOD);
                        break;
                    case "/":
                        // Modular division: Multiply with modular inverse
                        ans = (int) ((1L * operand1 * modularInverse(operand2, MOD)) % MOD);
                        break;
                }
                stack.push(ans);
            } else {
                stack.push(Integer.parseInt(s));
            }
        }
        return stack.pop();
    }
}