import java.util.*;
public class missingArrayElement {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int n=obj.nextInt();
        int m=obj.nextInt();
        int arr1[]=new int[n];
        int arr2[]=new int[m];
        for(int i=0;i<n;i++){
            arr1[i]=obj.nextInt();
        }
        for(int i=0;i<m;i++){
            arr2[i]=obj.nextInt();
        }
        Solution sc=new Solution();
        System.out.println(sc.answer(arr1, arr2));
        obj.close();
    }
}
class Solution{
    int answer(int arr1[],int arr2[]){
        int ans=0;
        HashSet<Integer> set = new HashSet<>();
        for (int num : arr2) {
            set.add(num);
        }
        for(int i=0;i<arr1.length;i++){
            if(set.contains(arr1[i])){
                continue;
            } else{
                ans=arr1[i];
            }
        }
        return ans;
    }
}