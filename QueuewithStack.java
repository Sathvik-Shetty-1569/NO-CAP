import java.util.Stack;
public class QueuewithStack {

    static class Pop{
    static Stack<Integer> s1 = new Stack<>();
    static Stack<Integer> s2 = new Stack<>();

    public static boolean isEmpty(){
        return s1.isEmpty();
    }

    public static void add(int data){
        s1.push(data);
    }

    public static int remove(){
        if(s1.isEmpty()){
            return -1;
        }
        while(!s1.isEmpty()){
            s2.push(s1.pop());
        }
        int data = s2.pop();
        while(!s2.isEmpty()){
            s1.push(s2.pop());
        }
        return data;

    }

    public static int peek(){
        if(s1.isEmpty()){
            return -1;
        }
        while(!s1.isEmpty()){
            s2.push(s1.pop());
        }
        int data = s2.peek();
        while(!s2.isEmpty()){
            s1.push(s2.pop());
        }
        return data;
    }
    }

    static class Push{
    
    static Stack<Integer> s1 = new Stack<>();
    static Stack<Integer> s2 = new Stack<>();

    public static boolean isEmpty(){
        return s1.isEmpty();
    }

    public static void add(int data){
       
            while(!s1.isEmpty()){
            s2.push(s1.peek());
            s1.pop();
            }
            s1.push(data);
            while(!s2.isEmpty()){
            s1.push(s2.peek());
            s2.pop();
            }
        }

        public static int remove(){
            if(isEmpty()){
                return -1;
            }
            return s1.pop();
        }

        public static int peek(){
            if(isEmpty()){
                return -1;
            }
            return s1.peek();
        }


    
    }


    public static void main(String args[]){
        Push q = new Push();
        q.add(1);
        q.add(2);
        q.add(3);
        while(!q.isEmpty()){
            System.out.print(q.remove()+" ");
        }
        System.out.println();

        Pop qp = new Pop();
        qp.add(1);
        qp.add(2);
        qp.add(3);
         while(!qp.isEmpty()){
            System.out.print(qp.remove()+" ");
        }
        System.out.println();
    }
}
