import java.util.Scanner;

public class DistributivePropertyGCDandLCM {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int x=obj.nextInt();
        int y=obj.nextInt();
        int z=obj.nextInt();
        System.out.println(Solution.findValue(x,y,z));
        obj.close();
    }
}
class Solution{
    public static long findValue(int x,int y,int z){
        long lcm1=LCM(x, y);
        long lcm2=LCM(x, z);
        return GCD(lcm1,lcm2);
    }
    public static long GCD(long x,long y){
        long dividend,divisor;
        if(x>y){
            dividend=x;
            divisor=y;
        }else{
            dividend=y;
            divisor=x;
        }
        long rem=dividend%divisor;
        while(rem!=0){
            dividend=divisor;
            divisor=rem;
            rem=dividend%divisor;
        }
        return divisor;
    }
    public static long LCM(long x,long y){
        long hcf=GCD(x, y);
        return (x*y)/hcf;
    }
}