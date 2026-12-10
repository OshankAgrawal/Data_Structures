import java.util.Scanner;

public class countOfDigit {
    public static int count(int num){
        if(num==0){
            return 0;
        }
        return 1+count(num/10);
    }
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int num=obj.nextInt();
        System.out.println("There are "+count(num)+" digits in the entered number.");
        obj.close();
    }
}
