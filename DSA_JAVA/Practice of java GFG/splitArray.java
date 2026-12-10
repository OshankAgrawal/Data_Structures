import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class splitArray {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int t=obj.nextInt();
        while(t-->0){
            int n=obj.nextInt();
            int arr[]=new int[n];
            for(int i=0;i<n;i++){
                arr[i]=obj.nextInt();
            }
            System.out.println(Solution.isPossible(n, arr));
        }
        obj.close();
    }
}
class Solution{
    public static boolean isPossible(int n,int arr[]){
        boolean flag=true;
        HashMap<Integer,Integer> map=new HashMap<>();
        HashSet<Integer> set=new HashSet<>();
        for(int num : arr){
            if(map.containsKey(num)){
                map.put(num, map.get(num)+1);
            }else{
                map.put(num, 1);
            }
            set.add(num);
        }int freq=0;
        for(HashMap.Entry<Integer,Integer> ele : map.entrySet()){
            if(ele.getValue()==1){
                flag=false;
                break;
            }else{
                freq=ele.getValue();
            }
        }
        for(int ele : set){
            if(map.get(ele)!=freq){
                flag=false;
                break;
            }
        }
        return flag;
    }
}