
public class QueueB {

    public static class LinkedListQueue{
        static Node head;
        static Node tail;
        public static class Node{
            int data;
            Node next;

            Node(int data){
                this.data = data;
                this.next = null;
            }
        }
        public static boolean isEmpty(){
            return head==null&&tail ==null;
        }

        public static void add(int data){
            if(head == null&& tail == null){
                head = tail = new Node(data);
            }
            else{
                Node temp = new Node(data);
                tail.next = temp;
                tail = temp;
            }
        }

        public static int remove(){
            if(isEmpty()){
                System.out.println("Queue is Empty");
                return-1;
            }else if(head==tail){
                int data = head.data;
                head = tail = null;
                return data;
            }
            else{
                int data = head.data;
                head = head.next;
                return data;
            }
        }

        public static int peek(){
            if(isEmpty()){
                return-1;
            }
            return head.data;
        }

        public static void printqueue(){
            Node temp = head;
            while(temp!=null){
                System.out.print(temp.data);
                temp = temp.next;
            }
            System.out.println();
        }
    }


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
            front = 0;
            }
            rear = (rear+1)%size;
            arr[rear] = data;
        }

        public static int remove(){
            if(isEmpty()){
                return -1;
            }

            if(front == rear){
                rear = front = -1;
            }
            else{
            front = (front +1)%size;

            }
            return arr[front];
        }

        public static int peek(){
            if(isEmpty()){
                return -1;
            }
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

        // CircularQueue q = new CircularQueue(6);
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


        LinkedListQueue ls = new LinkedListQueue();
        ls.add(8);
        ls.add(3);
        ls.add(2);
        ls.printqueue();
        System.out.println(ls.remove());
        System.out.println(ls.peek());
    }
}
