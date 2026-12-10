import java.util.*;
public class factorialOfLargeNumber {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int num=obj.nextInt();
        Solution sc=new Solution();
        System.out.println(sc.factorial(num));
    }
}
class Solution{
    ArrayList<Integer> answer(ArrayList<Integer> element){
        int n=element.size();
        for(int i=0;i<n/2;i++){
            Integer temp=element.get(i);
            element.set(i, element.get(n-1-i));
            element.set(n-i-1, temp);
        }
        return element;
    }
    ArrayList<Integer> factorial(int N) {
        long fact=1;
        int num=0;
        for(int i=1;i<=N;i++){
            fact =fact*i;
        }
        System.out.println(fact);
        ArrayList<Integer> arr=new ArrayList<>();
        while(fact!=0){
            num=(int)fact%10;
            arr.add(num);
            fact=fact/10;
        }
        return answer(arr);
    }
}