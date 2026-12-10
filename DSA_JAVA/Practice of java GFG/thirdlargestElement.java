import java.util.*;
public class thirdlargestElement {
    public static void main(String[] args){
        Scanner obj=new Scanner(System.in);
        int size=obj.nextInt();
        int arr[]=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=obj.nextInt();
        }
        Solution sc=new Solution();
        System.out.println(sc.thirdLargest(arr));
        obj.close();
    }
}
class Solution {
    int thirdLargest(int arr[]) {
        int ans=-9;
        if(arr.length<3){
            ans=-1;
        } else if(arr.length==3){
            Arrays.sort(arr);
            ans=arr[0];
        } else{
            Arrays.sort(arr);
            // int j=2;
            // for(int i=arr.length-1;i>0;i--){
            //     if(arr[i]==arr[i-1]){
            //         continue;
            //     } else{
            //         while(j>0){
            //             ans=arr[i-1];
            //             break;
            //         }
            //         j--;
            //     }
            // }
            ans=arr[arr.length-3];
        }
        return ans;
    }
}
