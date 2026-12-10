import java.util.Scanner;
public class nthTermOfSequence {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        long N=obj.nextLong();
        Solution sc=new Solution();
        System.out.println(sc.answer(N));
    }
}
class Solution{
    long answer(long N){
        long count=0;
        for(long i=1;i<=N;i++){
            for(long j=1;j<=i;j++){
                count++;
                if(count==N){
                    return j;
                }
            }
        }
        return count;
    }
}
