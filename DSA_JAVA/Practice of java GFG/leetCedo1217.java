import java.util.Scanner;

public class leetCedo1217 {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int t=obj.nextInt();
        obj.nextLine();
        while(t-->0){
            String input=obj.nextLine();
            String inputArray[]=input.split(" ");
            int array[]=new int[inputArray.length];
            for(int i=0;i<inputArray.length;i++){
                array[i]=Integer.parseInt(inputArray[i]);
            }
            System.out.println(Solution.minCost(array));
        }
        obj.close();
    }
}
class Solution{
    public static int minCost(int arr[]){
        int ans=0;
        int even=0,odd=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                even++;
            }else{
                odd++;
            }
        }
        if(even<odd){
            ans=even;
        }else if(odd<even){
            ans=odd;
        }else{
            ans=odd;
        }
        return ans;
    }
}