import java.util.Scanner;

public class maximumProductSubarray {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String input=obj.nextLine();
        String inputArray[]=input.split(" ");
        int array[]=new int[inputArray.length];
        for(int i=0;i<inputArray.length;i++){
            array[i]=Integer.parseInt(inputArray[i]);
        }
        Solution sc=new Solution();
        System.out.println(sc.maxProduct(array));
    }
}
class Solution{
    long maxProduct(int[] arr){
        long ans;
        long posProduct=1,negProduct=1;
        for(int num : arr){
            if(num==0){
                break;
            }else if(num>0){
                posProduct=posProduct*num;
            }else{
                negProduct=negProduct*num;
            }
        }
        if(negProduct>0){
            ans=posProduct*negProduct;
        }else{
            ans=posProduct;
        }
        return ans;
    }
}