import java.util.Scanner;
public class patternSet1 {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int num=obj.nextInt();
        Solution sc=new Solution();
        sc.answer(num);
        obj.close();
    }
}
class Solution{
    void answer(int n){
        for(int k=n;k>=1;k--){
            for(int i=n;i>=1;i--){
                for(int j=1;j<=k;j++){
                    System.out.print(i+" ");
                }
            }
            System.out.print("$");
        }
    }
}