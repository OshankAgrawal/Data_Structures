import java.util.ArrayList;

public class implementStackByAL {
    static class stackByAl{
        ArrayList<Integer> list=new ArrayList<>();

        public boolean isEmpty(){
            return list.size() == 0;
        }

        public void push(int data){
            list.add(data);
        }

        public int pop(){
            if(list.size()==0){
                return -1;
            }
            int size=list.size();
            int val=list.get(size-1);
            list.remove(size-1);

            return val;
        }

        public int peek(){
            if(list.size()==0){
                return -1;
            }
            int size=list.size();

            return list.get(size-1);
        }
    }

    public static void main(String[] args) {
        stackByAl s=new stackByAl();
        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);
        while (!s.isEmpty()) {
            System.out.println(s.pop());
        }
    }
}
