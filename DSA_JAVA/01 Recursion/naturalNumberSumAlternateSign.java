import java.util.Scanner;

public class naturalNumberSumAlternateSign {
    public static int claculateSum(int num){
        if(num==0) return 0;
        if(num%2==0)
            return claculateSum(num-1)-num;
        return claculateSum(num-1)+num;
    }
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int num=obj.nextInt();
        System.out.println(claculateSum(num));
        obj.close();
    }
}
