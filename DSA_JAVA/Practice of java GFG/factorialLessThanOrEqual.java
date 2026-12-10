import java.util.ArrayList;
import java.util.Scanner;

public class factorialLessThanOrEqual {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        long num=obj.nextLong();
        System.out.println(SolutionFactorial.factirialNumber(num));
        obj.close();
    }
}
class SolutionFactorial{
    public static ArrayList<Long> factirialNumber(long n){
        ArrayList<Long> list=new ArrayList<>();
        for(long i=1;i<=n;i++){
            long factorial=factorialCalculate(i);
            if(factorial>n){
                break;
            }else{
                list.add(factorial);
            }
        }
        return list;
    }
    public static long factorialCalculate(long num){
        long fact=1;
        for(long i=1;i<=num;i++){
            fact*=i;
        }
        return fact;
    }
}