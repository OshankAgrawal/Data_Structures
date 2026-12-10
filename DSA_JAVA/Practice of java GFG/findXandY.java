import java.util.Scanner;

public class findXandY {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int x=obj.nextInt();
        int y=obj.nextInt();
        int n=obj.nextInt();
        Solution sc=new Solution();
        int ans[]=sc.answer(x, y, n);
        for(int i=0;i<ans.length;i++){
            System.out.print(ans[i]+" ");
        }
        obj.close();
    }
}
class Solution{
    int[] answer(int a,int b,int n){
        int ans[]=new int[2];
        // for(int x=1;x<n;x++){
        //     for(int y=1;b*y<n;y++){
        //         if(a*x+b*y==n){
        //             ans[0]=x;
        //             ans[1]=y;
        //             break;
        //         }
        //     }
        // }
        int x=1;
        while(a*x <= n){
            if((n-a*x)%b==0){
                ans[1]=(n-a*x)/b;
                ans[0]=x;
                break;
            }
            x++;
        }
        if(a*x > n){
            ans[0]=ans[1]=-1;
        }
        return ans;
    }
}