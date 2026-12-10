import java.util.Scanner;

public class middleOfThree {
    public static void main(String args[]){
        Scanner obj=new Scanner(System.in);
        int a=obj.nextInt();
        int b=obj.nextInt();
        int c=obj.nextInt();
        int middle=Solution.middleElement(a, b, c);
        System.out.println(middle);
        obj.close();
    }
}
class Solution{
    public static int middleElement(int a,int b,int c){
        int ans=0;
        if(a>b){
            if(b>c){
                ans=b;
            }else{
                if(a>c){
                    ans=c;
                }else{
                    ans=a;
                }
            }
        }else{
            if(a>c){
                ans=a;
            }else{
                if(b>c){
                    ans=c;
                }else{
                    ans=b;
                }
            }
        }
        return ans;
    }
}