import java.util.Scanner;

public class powerOf2 {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        long num=obj.nextLong();
        System.out.println(num);
        if(Solution.isPowerOfTwo(num)){
            System.out.println("True.");
        }else{
            System.out.println("False.");
        }
        
    }
}
class Solution{
    public static boolean isPowerOfTwo(long n){
        boolean flag=false;
        long i=0;
        do{
            if(n==(long)Math.pow(2, i)){
                flag=true;
                break;
            }else if(n < (long)Math.pow(2, i)){
                break;
            }
            System.out.println(Math.pow(2, i)+" "+i);
            i++;
        }while(i<n/2+1);
        return flag;
    }
}