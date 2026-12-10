import java.util.ArrayList;
import java.util.Scanner;
public class alternatePositiveNegative {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String input=obj.nextLine();
        String[] inputarray=input.split(" ");
        ArrayList<Integer> arr=new ArrayList<>();
        for(String s : inputarray){
            arr.add(Integer.parseInt(s));
        }
        Solution sc=new Solution();
        sc.answer(arr);
        System.out.println(arr);
        obj.close();
    }
}
class Solution{
    void answer(ArrayList<Integer> arr){
        ArrayList<Integer> posArr=new ArrayList<>();
        ArrayList<Integer> negArr=new ArrayList<>();
        for(int i=0;i<arr.size();i++){
            if(arr.get(i)>=0){
                posArr.add(arr.get(i));
            }else{
                negArr.add(arr.get(i));
            }
        }
        int posIdx=0,negIdx=0;
        boolean posTurn=true;
        for(int i=0;i<arr.size();i++){
            if(posTurn){
                if(posIdx < posArr.size()){
                    arr.set(i, posArr.get(posIdx));
                    posIdx++;
                }else{
                    arr.set(i, negArr.get(negIdx));
                    negIdx++;
                }
            }else{
                if(negIdx < negArr.size()){
                    arr.set(i, negArr.get(negIdx));
                    negIdx++;
                }else{
                    arr.set(i, posArr.get(posIdx));
                    posIdx++;
                }
            }
            posTurn = !posTurn;
        }
    }
}