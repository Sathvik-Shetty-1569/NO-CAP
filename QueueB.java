
public class QueueB {

    public static class CircularQueue{
        static int size ;
        static int arr[];
        static int rear;
        static int front;

        CircularQueue(int n){
            size = n;
            arr = new int[n];
            rear = -1;
            front = -1;
        }

        public static boolean isEmpty(){
            return rear==-1&&front==-1;
        }

        public static boolean isFull(){
            return (rear+1)%size == front;
        }

        public static void add(int data){
            if(isFull()){
                System.out.println("Queue is FUll");
            }
            if(front == -1){
            front = (front+1)%size;
            }
            rear = (rear+1)%size;
            arr[rear] = data;
        }

        public static int remove(){
            if(isEmpty()){
                return -1;
            }
            front = (front +1)%size;
            return arr[front];
        }

        public static int peek(){
            return arr[front];
        }

        public static void printqueue(){
            for(int i = front;i<=rear;i++){
                System.out.print(arr[i]+" ");
            }
            System.out.println();
        }
    }



    public static class Queue{
        static int arr[];
        static int rear ;
        static int size;
        Queue(int n){
            arr = new int[n];
            rear = -1;
            size = n;
        }

        public static boolean isEmpty(){
            return rear==-1;
        }

        public static void add(int data){
            if(rear == size-1){
                System.out.println("Queue is Full");
                return;
            }
            rear = rear+1;
            arr[rear] = data;

        }

        public static int remove(){
            if(rear==-1){
                System.out.println("Queue is Empty");
                return -1;
            }
            int front = arr[0];
            for(int i = 0;i<rear;i++){
                arr[i] = arr[i+1];
            }
            return front;
        }

        public static int peek(){
            if(rear==-1){
                return -1;
            }

            return arr[0];
        }

        public static void printqueue(){
            for(int i = 0;i<=rear;i++){
                System.out.print(arr[i]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        // Queue q = new Queue(6);
        // q.add(1);
        // q.add(2);
        // q.add(4);
        // q.add(8);
        // q.add(7);
        // q.add(4);

        // q.printqueue();
        // q.remove();
        // System.out.println(q.peek());
        // q.printqueue();

        CircularQueue q = new CircularQueue(6);
        q.add(1);
        q.add(2);
        q.add(4);
        q.add(8);
        q.add(7);
        q.add(4);

        q.printqueue();
        q.remove();
        System.out.println(q.peek());
        q.printqueue();
    }
}
