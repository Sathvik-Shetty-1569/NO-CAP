import java.util.ArrayList;
public class Stack {    
        public static Node head;
        public static class  Node {
                int data ;
                Node next;

                 Node(int data){
                        this.data = data;
                        this.next = null;
                }
        }

        public static class StackLinkedList{
                public static boolean isEmpty(){
                        return head==null;
                }

                public static void push(int data){
                        Node temp = new Node(data);
                        temp.next = head;
                        head = temp;
                }

                public static int pop(){

                        if(isEmpty()){
                                return -1;
                        }
                        int val = head.data;
                        head = head.next;
                        return val;
                }

                public static int peek(){

                        if(isEmpty()){
                                return -1;
                        }

                        return head.data;
                }
        }

        public static class StackArraylist{
                static ArrayList<Integer> arr = new ArrayList<>();
                public static boolean isEmpty(){
                        return arr.size() == 0;
                }

                public static void push(int data){
                        arr.add(data);  
                }

                public static int pop(){

                        if(isEmpty()){
                                return -1;
                        }
                        int top = arr.get(arr.size()-1);
                        arr.remove(arr.size()-1);
                        return top;
                }


                public static int peek(){
                        if(isEmpty()){
                                return -1;
                        }
                return arr.get(arr.size()-1);
                }

        }
        public static void main(String args[]){

        // StackArraylist ss = new StackArraylist();
        // ss.push(2);
        // ss.push(3);
        // ss.push(4);
        // ss.push(1);

        // while(!ss.isEmpty()){
        //        System.out.println(ss.pop()) ;
        // }

        StackLinkedList sl = new StackLinkedList();
        sl.push(1);
        sl.push(2);
        sl.push(4);
        sl.push(5);

        while(!sl.isEmpty()){
                System.out.print(sl.pop()+ "->");
        }
        System.out.print("null");
        }

}
