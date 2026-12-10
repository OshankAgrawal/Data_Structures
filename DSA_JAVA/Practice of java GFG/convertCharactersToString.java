import java.util.Scanner;

public class convertCharactersToString {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String input=obj.nextLine();
        String inputArray[]=input.split(" ");
        char arr[]=new char[inputArray.length];
        for(int i=0;i<inputArray.length;i++){
            arr[i]=inputArray[i].charAt(0);
        }
        System.out.println(Solution.charTostr(arr));
        obj.close();
    }
}
class Solution{
    public static String charTostr(char s[]){
        StringBuilder string=new StringBuilder();
        for(int i=0;i<s.length;i++){
            string.append(s[i]);
        }
        return string.toString();
    }
}