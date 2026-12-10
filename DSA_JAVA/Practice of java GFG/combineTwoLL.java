import java.util.Scanner;

public class combineTwoLL {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        linkedlist list1=new linkedlist();
        linkedlist list2=new linkedlist();
        String input1=obj.nextLine();
        String input2=obj.nextLine();
        String inputArray1[]=input1.split(" ");
        for(String s : inputArray1){
            if(s.equals("-1")){
                break;
            }else{
                list1.add(Integer.parseInt(s));
            }
        }
        String inputArray2[]=input2.split(" ");
        for(String s : inputArray2){
            if(s.equals("-1")){
                break;
            }else{
                list2.add(Integer.parseInt(s));
            }
        }
        answer2 sc=new answer2();
        Node h1=list1.head;
        Node h2=list2.head;
        Node ans=sc.sortList(h1, h2);
        Node temp=ans;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
        obj.close();
    }
}
class answer{
    public Node sortList(Node h1,Node h2){
        linkedlist list=new linkedlist();
        Node temp1=h1;
        Node temp2=h2;
        boolean flag=true;
        while(temp1!=null && temp2!=null){
            if(flag){
                while(temp1!=null){
                    if(temp1.data<temp2.data){
                        list.add(temp1.data);
                        temp1=temp1.next;
                    }else{
                        break;
                    }
                }
                flag=!flag;
            }else{
                while(temp2!=null){
                    if(temp1.data>temp2.data){
                        list.add(temp2.data);
                        temp2=temp2.next;
                    }else{
                        break;
                    }
                }
                flag=!flag;
            }
        }
        if(temp1!=null){
            while(temp1!=null){
                list.add(temp1.data);
                temp1=temp1.next;
            }
        }
        if(temp2!=null){
            while(temp2.next!=null){
                list.add(temp2.data);
                temp2=temp2.next;
            }
        }
        Node ans=list.head;
        return ans;
    }
}
class answer2{
    public Node sortList(Node h1,Node h2){
        Node n=new Node(0);
        Node dummy=n;
        Node current=dummy;
        while (h1 != null && h2 != null) {
            if (h1.data <= h2.data) {
                current.next = h1;
                h1 = h1.next;
            } else {
                current.next = h2;
                h2 = h2.next;
            }
            current = current.next;
        }
        if (h1 != null) {
            current.next = h1;
        } else if (h2 != null) {
            current.next = h2;
        }
        return dummy.next;
    }
}