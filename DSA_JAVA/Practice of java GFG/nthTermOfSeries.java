import java.util.Scanner;
public class nthTermOfSeries {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int N=obj.nextInt();
        Solution ob=new Solution();
        System.out.println(ob.answer(N));
        obj.close();
    }
}
class Solution{
    int Ap(int n){
        int var=2;
        for(int i=0; i<n; i++){
            var = var + 1;
        }
        return var;
    }
    int answer(int N){
        int term=1;
        for(int i=0;i<N-1;i++){
            term=term+Ap(i);
        }
        return term;
    }
}