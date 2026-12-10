import java.util.ArrayList;
import java.util.Scanner;
public class javaCollection {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int N=obj.nextInt();
        int Q=obj.nextInt();
        ArrayList<Integer> A=new ArrayList<>();
        for(int i=0;i<N;i++){
            A.add(obj.nextInt());
        }
        ArrayList<Integer> Query=new ArrayList<>();

        if(Q==1){
            Query.add(obj.nextInt());
            Query.add(obj.nextInt());
        }else{
            Query.add(obj.nextInt());
        }
        ArrayList<Integer> list=Solution.answer(N, A, Q, Query);
        for(int i=0;i<list.size();i++){
            System.out.print(list.get(i));
            if(i < list.size() -1){
                System.out.print(" ");
            }
        }
        obj.close();
    }
}
class Solution{
    static ArrayList<Integer> answer(int N,ArrayList<Integer> A,int Q,ArrayList<Integer> Query){
        ArrayList<Integer> list=new ArrayList<>();
        if(Q==1){
            if(Query.get(0)>=0 && Query.get(0)<=A.size()){
                A.add(Query.get(0),Query.get(1));
                return A;
            }
        }
        if(Q==2){
            int lastIdx=-1;
            for(int i=0;i<N;i++){
                if(Query.get(0).equals(A.get(i))){
                    lastIdx=i;
                }
            }
            list.add(lastIdx);

            // if (Q == 2) {
            //     int val = Query.get(0);
            //     int lastIdx = -1;
            //     for (int  i = 0;i <N; i++) {
            //         if (A.get(i).equals(val)) {
            //             lastIdx = i;
            //         }
            //     }
            //     list.add(lastIdx);
            // }
        }
        return list;
    } 
}