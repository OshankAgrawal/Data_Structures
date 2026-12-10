import java.util.*;
public class specialArrayReversal {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String s=obj.nextLine();
        String ans=Solution.reverse(s);
        System.out.println(ans);
        obj.close();
    }
}
class Solution{
    public static String reverse(String s){
        StringBuilder str=new StringBuilder();
        for(int i=0;i<s.length();i++){
            if((s.charAt(i)<123 && s.charAt(i)> 96) || (s.charAt(i)>64 && s.charAt(i)<91)){
                str.append(s.charAt(i));
            }
        }
        str.reverse();
        StringBuilder rev=new StringBuilder(s);
        for(int i=0;i<rev.length();i++){
            if(!((s.charAt(i)<123 && s.charAt(i)> 96) || (s.charAt(i)>64 && s.charAt(i)<91))){
                continue;
            }else{
                String ch=str.substring(0,1);
                str.delete(0, 1);
                rev.replace(i, i+1, ch);
            }
        }
        return rev.toString();
    }
}
class WrongSolution{
    // This solution is wrong because i intereprete the question wrong
    // Question is:-
        // Given a string S, containing special characters and all the alphabets,
        // reverse the string without affecting the positions of the special characters.
        // exampled test case:-
        // Input:- "A&B" Output:- "B&A"
        // Input:- "A&x#" Output:- "x&A#"
    // I interepret it like this:-
        // I think that the special character is '&' but i takes all the
        // special character not only one 
        // I read the second example as '&' is the special character
        // we replace the position of 'A' and 'x' and remaining is same as the input
        // because the length of string before the '&' must be equal to the after the '&'
    // So i made a own test case:-
        // Input:- OSHANK&agrawaloshank
        // Output:- agrawa&OSHANKloshank
    // But this is wrong right is
        // Input:- (m$t$`az]$bsyly$l$tnikelx
        // Output:- (x$l$`ek]$intly$l$ysbzatm
    public static String reverse(String s){
        StringBuilder str=new StringBuilder(s);
        int idx=str.indexOf("&");
        String temp=str.substring(0,idx);
        int var=temp.length();
        String temp2=str.substring(idx+1,idx+var+1);
        str.replace(0, idx, temp2);
        str.replace(idx+1, idx+var+1, temp);
        return str.toString();
    }
}