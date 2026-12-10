import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class shikanjiStall {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int t=obj.nextInt();
        while(t-->0){
            int n=obj.nextInt();
            ArrayList<Integer> list=new ArrayList<>();
            for(int i=0;i<n;i++){
                list.add(obj.nextInt());
            }
            System.out.println(Solution.countChanges(list, n));
            System.out.println(Solution2.countChanges(list, n));
        }
        obj.close();
    }
}
class Solution{
    // If we want to play with the amount not with the currency notes in that case this solution is right
    public static boolean countChanges(ArrayList<Integer> bill,int n){
        int balance=0;
        boolean flag=true;
        for(int i=0;i<n;i++){
            if(bill.get(i)==5){
                balance += bill.get(i);
            }else{
                balance -= bill.get(i)-5;
                if(balance<0){
                    flag=false;
                    break;
                }else{
                    balance += bill.get(i);
                }
            }
        }
        return flag;
    }
}
class Solution2{
    // If we want to play with the currency notes in that case this solution is right
    public static boolean countChanges(ArrayList<Integer> bill,int n){
        boolean flag=true;
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(5, 0);
        map.put(10, 0);
        map.put(20, 0);
        for(int i=0;i<n;i++){
            int num=bill.get(i);
            if(num==5){
                map.put(num, map.get(num)+1);
            }else if(num==10){
                map.put(num, map.get(num)+1);
                map.put(5, map.get(5)-1);
                if(map.get(5)<0){
                    flag=false;
                    break;
                }
            }else{
                if(map.get(10)>0){
                    map.put(10, map.get(10)-1);
                    map.put(5, map.get(5)-1);
                }else{
                    map.put(5, map.get(5)-3);
                }
                if(map.get(5)<0 || map.get(10)<0){
                    flag=false;
                    break;
                }
            }
        }
        return flag;
    }
}