import java.util.Scanner;

public class sumOfSeries {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        System.out.println("Enter any one number....");
        int num=obj.nextInt();
        int sum=0;
        for(int i=1;i<=num;i++){
            sum = sum  + (i*i*i);
        }
        System.out.println("Sum of series after getting \ncube of each term "+ sum);
        obj.close();
    }
}
