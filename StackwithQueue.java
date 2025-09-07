import java.util.LinkedList;
import java.util.Queue;
public class StackwithQueue {

    public static class Push{
         static Queue<Integer> q1 = new LinkedList<>();
        static Queue<Integer>q2 = new LinkedList<>();


        public static boolean isEmpty(){
            return q1.isEmpty();

        }

        public static void add(int data){
            if(q1.isEmpty()){
            q1.add(data);}
            else{
                while(!q1.isEmpty()){
                    q2.add(q1.remove());
                }
                q1.add(data);
                while(!q2.isEmpty()){
                    q1.add(q2.remove());
                }
            }
        }

        public static int pop(){
            if(isEmpty()){
                return -1;
            }
            int data = q1.remove();
            return data;
        }

        public static int peek(){
           if(isEmpty()){
                return -1;
            }
            
            return q1.peek();
    }

    public static class Pop{

        static Queue<Integer> q1 = new LinkedList<>();
        static Queue<Integer>q2 = new LinkedList<>();


        public static boolean isEmpty(){
            return q1.isEmpty()&&q2.isEmpty();

        }

        public static void add(int data){
            if(!q1.isEmpty()){
            q1.add(data);}
            else{
                q2.add(data);
            }
        }

        public static int pop(){
            if(isEmpty()){
                return -1;
            }
            int last =-1;

            if(!q1.isEmpty()){
            while(!q1.isEmpty()){
                last = q1.remove();
                if(q1.isEmpty()){
                break;
                }
                q2.add(last);
            }
        }
        else{
             while(!q2.isEmpty()){
                last = q2.remove();
                if(q2.isEmpty()){
                break;
                }
                q1.add(last);
            }
        }

          
            return last;
        }

        public static int peek(){
            if(isEmpty()){
                return -1;
            }
            
            int last =-1;

            if(!q1.isEmpty()){
            while(!q1.isEmpty()){
                last = q1.remove();
                q2.add(last);
                
            }
            return last;
        }
        else{
             while(!q2.isEmpty()){
                last = q2.remove();
                q1.add(last);
            }
            return last;
        }
        }
    } 
    public static void main(String args[]){

        // Pop q = new Pop();
        // q.add(3);
        // q.add(4);
        // q.add(9);

        // q.pop();
        // System.out.println(q.peek());
        // while(!q.isEmpty()){
        //     System.out.print(q.pop()+" ");
        // }System.out.println();


        Push q = new Push();
        q.add(3);
        q.add(4);
        q.add(9);

        q.pop();
        System.out.println(q.peek());
        while(!q.isEmpty()){
            System.out.print(q.pop()+" ");
        }System.out.println();


        
    }
    }
}
