import java.util.Scanner;
//Recursion Question to calculate the power of a number (i.e. x^n) with stack height equal to 'n'
public class powerOfNumber {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int num=obj.nextInt();
        int pow=obj.nextInt();
        System.out.println(calPower(num,pow));
        obj.close();
    }
    public static int calPower(int num,int pow){
        if(pow==0){
            return 1;
        }
        if(num==0){
            return 0;
        }
        int powNm1=calPower(num, pow-1);
        int powNum=num*powNm1;
        return powNum;
    }
}
