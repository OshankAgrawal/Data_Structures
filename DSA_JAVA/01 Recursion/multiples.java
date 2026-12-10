import java.util.Scanner;

public class multiples {
    public static void printMultiple(int num,int k){
        if(k==0){
            return;
        }
        printMultiple(num, k-1);
        System.out.print(num*k+" ");
    }
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int num=obj.nextInt();
        int k=obj.nextInt();
        printMultiple(num, k);
        obj.close();
    }
}
