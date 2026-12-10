import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class plusOne {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int num=obj.nextInt();
        obj.nextLine();
        String input=obj.nextLine();
        String inputArray[]=input.split(" ");
        ArrayList<Integer> list=new ArrayList<>();
        for(String s : inputArray){
            list.add(Integer.parseInt(s));
        }
        System.out.println(Solution.increment(list, num));
        System.out.println(Solution2.increment(list));
        obj.close();
    }
}
class Solution{
    public static ArrayList<Integer> increment(ArrayList<Integer> list,int n){
        ArrayList<Integer> list2=new ArrayList<>();
        long num=0;
        for(int i=0;i<n;i++){
            num=num*10+list.get(i);
        }
        num++;
        List<Integer> remainingList=list.subList(n, list.size());
        while(num!=0){
            long x=num%10;
            list2.add((int)x);
            num=num/10;
        }
        Collections.reverse(list2);
        list2.addAll(remainingList);
        return list2;
    }
}
class Solution2{
    public static ArrayList<Integer> increment(ArrayList<Integer> list2){
        ArrayList<Integer> list=new ArrayList<>(list2);
        int size=list.size();
        int i;
        for(i=size-1;i>=0;i--){
            if(list.get(i)<9){
                int lk=list.get(i)+1;
                list.set(i, lk);
                break;
            }
        }
        if(i==-1){
            list.add(0, 1);
            i++;
            size++;
        }
        for(int j=i+1;j<size;j++){
            list.set(j, 0);
        }
        while(list.get(0)==0){
            list.remove(0);
        }
        return list;
    }
}
class Solution3 {
    // 
    static ArrayList<Integer> increment(ArrayList<Integer> arr , int N) {
        
        // Add 1 to last digit and find carry 
        int x = arr.get(N-1);
        arr.set(N-1,x+1);
        int carry = arr.get(N-1)/10; 
        x = arr.get(N-1);
        arr.set(N-1,x%10);
      
        // Traverse from second last digit 
        for (int i=N-2; i>=0; i--) 
        { 
            if (carry == 1) 
            { 
                x = arr.get(i);
                arr.set(i,x+1); 
                carry = arr.get(i)/10; 
                x = arr.get(i);
                arr.set(i,x%10);
            } 
        } 
      
        // If carry is 1, we need to add 
        // a 1 at the beginning of vector 
        if (carry == 1) 
            arr.add(arr.get(0), 1); 
        
        return arr;
    }
}