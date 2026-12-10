import java.util.HashMap;
import java.util.Scanner;

public class findSingleElement {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String str=obj.nextLine();
        String strArray[]=str.split(" ");
        int nums[]=new int[strArray.length];
        for(int i=0;i<strArray.length;i++) nums[i]=Integer.parseInt(strArray[i]);
        System.out.println(SolutionSingleElement.getSingleElement(nums));
    }
}
class SolutionSingleElement{
    public static int getSingleElement(int []arr){
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num:arr) map.put(num,map.getOrDefault(num,0)+1);
        for(HashMap.Entry<Integer,Integer> ele:map.entrySet()){
            if(ele.getValue()==1) return ele.getKey();
        }
        return -1;
    }
}