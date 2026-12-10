import java.util.ArrayList;
import java.util.Scanner;

public class sumOfNumbersInString {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int t=obj.nextInt();
        obj.nextLine();
        while(t-->0){
            String str=obj.nextLine();
            System.out.println("Sum 1 is "+Solution.sum(str));
            System.out.println("Sum 2 is "+Solution2.sum(str));
            // System.out.println("Sum 3 is "+Solution3.sum(str));
        }
    }
}
class Solution{
    public static long sum(String str){
        long sum=0;
        StringBuilder s=new StringBuilder(str);
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if((ch>63 && ch<91) || (ch>96 && ch<123)){
                s.replace(i, i+1, " ");
            }
        }
        str=s.toString();
        String input[]=str.split(" ");
        ArrayList<Integer> list=new ArrayList<>();
        for(String st:input){
            if(st==""){
                continue;
            }
            list.add(Integer.parseInt(st));
        }
        for(int i=0;i<list.size();i++){
            sum=sum+list.get(i);
        }
        return sum;
    }
}
class Solution2{
    public static long sum(String str){
        long sum=0;
        StringBuilder numeric=new StringBuilder();
        for(char ch : str.toCharArray()){
            if(Character.isDigit(ch)){
                numeric.append(ch);
            }else{
                if(numeric.length()>0){
                    sum += Integer.parseInt(numeric.toString());
                    numeric.setLength(0);
                }
            }
        }
        if (numeric.length() > 0) {
            sum += Integer.parseInt(numeric.toString());
        }
        return sum;
    }
}
class Solution3{
    public static long sum(String str){
        long sum=0;
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=0;i<str.length();i++){
            Character ch=str.charAt(i);
            if(ch>47 && ch<58){
                list.add(Integer.parseInt(ch.toString())-48);
            }else{
                long sumHalf=0;
                for(int j=0;j<list.size();i++){
                    sumHalf += list.get(j);
                }
                list.removeAll(list);
                sum += sumHalf;
            }
        }
        return sum;
    }
}