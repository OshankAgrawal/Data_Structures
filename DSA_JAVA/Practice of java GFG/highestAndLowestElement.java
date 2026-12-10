import java.util.HashMap;
import java.util.Scanner;

public class highestAndLowestElement {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String input=obj.nextLine();
        String inputString[]=input.split(" ");
        int array[]=new int[inputString.length];
        for(int i=0;i<inputString.length;i++){
            array[i]=Integer.parseInt(inputString[i]);
        }
        int ans[]=new int[2];
        ans=Solution.element(array);
        System.out.println(ans[0]+" "+ans[1]);
        obj.close();
    }
}
class Solution{
    public static int[] element(int arr[]){
        int ans[]={Integer.MIN_VALUE,Integer.MAX_VALUE};
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num : arr){
            if(map.containsKey(num)){
                map.put(num, map.get(num)+1);
            }else{
                map.put(num, 1);
            }
        }
        int max=0,min=Integer.MAX_VALUE;
        for(HashMap.Entry<Integer,Integer> ele : map.entrySet()){
            if(max <= ele.getValue()){
                max=ele.getValue();
            }
            if(min >= ele.getValue()){
                min=ele.getValue();
            }
        }
        int maxEle,minEle;
        for(HashMap.Entry<Integer,Integer> ele : map.entrySet()){
            if(max == ele.getValue()){
                maxEle=ele.getKey();
                if(ans[0]<=maxEle){
                    ans[0]=maxEle;
                }
            }
            if(min == ele.getValue()){
                minEle=ele.getKey();
                if(ans[1]>=minEle){
                    ans[1]=minEle;
                }
            }
        }
        return ans;
    }
}