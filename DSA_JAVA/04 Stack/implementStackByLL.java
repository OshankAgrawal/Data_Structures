public class implementStackByLL{
    static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data = data;
            next = null;
        }
    }
    static class stackByLL{
        public Node head;

        public boolean isEmpty(){
            return head == null;
        }

        public void push(int data){
            Node newNode = new Node(data);
            
            if(isEmpty()){
                head = newNode;
                return;
            }
            newNode.next = head;
            head = newNode;
        }

        public int pop(){
            int top = head.data;

            if(isEmpty()){
                return -1;
            }
            head = head.next;

            return top;
        }

        public int peek(){
            if(isEmpty()){
                return -1;
            }

            return head.data;
        }

    }

    public static void main(String[] args) {
        stackByLL s=new stackByLL();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);
        while (!s.isEmpty()) {
            System.out.println(s.pop());
        }
    }
}