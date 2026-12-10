class ListNode{
    int val;
    ListNode next;
    
    ListNode(int val){
        this.val = val;
        this.next = null;
    }

    ListNode(int val, ListNode next){
        this.val = val;
        this.next = next;
    }
}
class linkedList{
    ListNode head;
    ListNode tail;

    void appendNode(int data){
        ListNode temp=new ListNode(data);
        if(head==null){
            head=temp;
        }else{
            tail.next=temp;
        }
        tail=temp;
    }
}
public class linked {
    public static void main(String[] args) {
        ListNode head=new ListNode(10);
        System.out.println(head.next);
        ListNode node=new ListNode(20, head);
        System.out.println(node.val+" "+node.next.val);
        ListNode node2=new ListNode(30, node);
        System.out.println(node2.val+" "+node2.next.val+" "+node2.next.next.val+" "+node2.next.next.next);
        ListNode temp=node2;
        while(temp!=null){
            System.out.println(temp.val);
            temp=temp.next;
        }

    }
}
