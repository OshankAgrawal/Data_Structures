import java.util.Scanner;

public class try2 {
    public static void main (String args[]){
        Scanner obj=new Scanner(System.in);
        int num1=obj.nextInt();
        int num2=obj.nextInt();
        System.out.println("Sum is "+(num1+num2));
        obj.close();
    }
}
