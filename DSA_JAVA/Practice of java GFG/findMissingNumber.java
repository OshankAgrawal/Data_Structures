import java.util.ArrayList;
import java.util.Scanner;

public class findMissingNumber {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int k=obj.nextInt();
        obj.nextLine();
        String str=obj.nextLine();
        String strArray[]=str.split(",");
        int nums[]=new int[strArray.length];
        for(int i=0;i<strArray.length;i++) nums[i]=Integer.parseInt(strArray[i]);
        System.out.println(SolutionMissingNumber.missingNumber1(nums, k));
        System.out.println(SolutionMissingNumber.missingNumber2(nums, k));
        System.out.println(SolutionMissingNumber.missingNumber3(nums, k));
        obj.close();
    }
}
class SolutionMissingNumber{
    public static int missingNumber1(int nums[],int k){
        ArrayList<Integer> list=new ArrayList<>();
        int i=1;
        for(int num:nums) list.add(num);
        for(;i<=k;i++){
            if(!(list.contains(i))){
                break;
            }
        }
        return i;
    }
    public static int missingNumber2(int nums[],int k){
        int sum=0;
        for(int num:nums) sum+=num;
        int totalSum=(k*(k+1))/2;
        return totalSum-sum;
    }
    public static int missingNumber3(int nums[],int k){
        int xor1=0,xor2=0;
        for(int i=0;i<k-1;i++){
            xor1=xor1^nums[i];
            xor2=xor2^(i+1);
        }
        xor2=xor2^k;
        return xor1^xor2;
    }
}
