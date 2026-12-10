import java.util.Scanner;

public class printNto1{
    public static void print(int i){
        if(i==0){
            return;
        }
        System.out.print(i+" ");
        print(i-1);
        return;
    }
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int num=obj.nextInt();
        print(num);
        obj.close();
    }
}