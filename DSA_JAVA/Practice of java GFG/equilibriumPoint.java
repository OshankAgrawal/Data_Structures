import java.util.Scanner;

public class equilibriumPoint {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String input=obj.nextLine();
        String inputArray[]=input.split(" ");
        long array[]=new long[inputArray.length];
        for(int i=0;i<inputArray.length;i++){
            array[i]=Integer.parseInt(inputArray[i]);
        }
        System.out.println(Solution.answer(array));
    }
}
class Solution{
    public static int answer(long arr[]){
        int ans=-1;
        int n=arr.length;
        long beforeSum=0,afterSum=0;
        for(int i=0;i<arr.length;i++){
            if(i<n/2){
                beforeSum=beforeSum+arr[i];
            }else if(i>n/2){
                afterSum=afterSum+arr[i];
            }
        }
        System.out.println(beforeSum+" "+afterSum);
        if(beforeSum>afterSum){
            beforeSum=0;afterSum=0;
            for(int i=0;i<arr.length;i++){
                if(i<(n/2)-1){
                    beforeSum=beforeSum+arr[i];
                }else if(i>(n/2)-1){
                    afterSum=afterSum+arr[i];
                }
            }
        }
        System.out.println(beforeSum+" "+afterSum);
        if(beforeSum==afterSum){
            ans=(n/2)+1;
        }
        return ans;
    }
}