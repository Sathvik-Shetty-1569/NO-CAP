import java.util.Deque;
import java.util.LinkedList;
public class Deques {

    static class Stack{
        static Deque <Integer> d = new LinkedList<>();
        public static void push(int data){
            d.addLast(data);
        }
        public static boolean isEmpty(){
            return d.isEmpty();
        }
        public static int pop(){
            int data = d.removeLast();
            return data;
        }
        public static int peek(){
            return d.getLast();
        }
    }

    public static class Queue{
        static Deque <Integer> d = new LinkedList<>();
        public static void push(int data){
            d.addLast(data);
        }
        public static boolean isEmpty(){
            return d.isEmpty();
        }
        public static int pop(){
            int data = d.removeFirst();
            return data;
        }
        public static int peek(){
            return d.getFirst();
        }
    }
    public static void main(String args[]){
        Stack s = new Stack();
        s.push(1);
        s.push(2);
        s.push(0);
        System.out.println(s.peek());
        while(!s.isEmpty()){
            System.out.print(s.pop());
        }System.out.println();



        Queue q = new Queue();
        q.push(1);
        q.push(2);
        q.push(3);
        System.out.println(q.peek());
        while(!q.isEmpty()){
            System.out.print(q.pop());
        }System.out.println();

    }
}
