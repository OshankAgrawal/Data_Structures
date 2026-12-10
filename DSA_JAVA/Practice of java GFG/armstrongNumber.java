import java.util.*;

public class armstrongNumber{
	
	public static void main(String[] args) {
		// Write your code here
		Scanner obj=new Scanner(System.in);
		int t=obj.nextInt();
		while(t-->0){
			int orgNum=obj.nextInt();
			Solution sc=new Solution();
			if(sc.checkArmstrong(orgNum)){
				System.out.println("YES");
			}else{
				System.out.println("NO");
			}
		}
		obj.close();
	}
}
class Solution{
	public boolean checkArmstrong(int n){
		int orgNum=n;
		int num=n;
		int count=0;
		while(num!=0){
			count++;
			num/=10;
		}
		double sum=0;
		int rem=0;
		while(n!=0){
			rem=n%10;
			sum=sum+Math.pow(rem,count);
			n/=10;
		}
		if(orgNum==sum){
			return true;
		}
		return false;
	}
}