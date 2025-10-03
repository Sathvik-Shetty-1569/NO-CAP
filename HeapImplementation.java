import java.util.ArrayList;

public class HeapImplementation {

    static class Heap{
        ArrayList<Integer> arr = new ArrayList<>();

        public void add(int data){
            arr.add(data);

            int x = arr.size()-1;
            int par = (x-1)/2;

            while(arr.get(x) < arr.get(par)){
                int temp = arr.get(x);
                arr.set(x, arr.get(par));
                arr.set(par, temp);
                x = par;
                par = (x-1)/2;
            }
        }

        public int peek(){
            return arr.get(0);
        }

        public void heapify(int i){

            int l = 2*i+1;
            int r = 2*i+2;
            int mid = i;
            if(l<arr.size() && arr.get(mid)>arr.get(l)){
                mid = l;
            }
             if(r<arr.size() && arr.get(mid)>arr.get(r)){
                mid = r;
            }
            if(i!=mid){
                int temp = arr.get(i);
                arr.set(i, arr.get(mid));
                arr.set(mid, temp);
                heapify(mid);
            }
        }

        public void remove(){
            int temp = arr.get(0);
            arr.set(0, arr.get(arr.size()-1));
            arr.set(arr.size()-1, temp);


            arr.remove(arr.size()-1);

            heapify(0);
        }

        public boolean isEmpty(){
            return arr.size() == 0;
        }
    }
    public static void main(String args[]){
        Heap hm = new Heap();
        hm.add(3);
        hm.add(4);
        hm.add(2);
        hm.add(1);

        while(!hm.isEmpty()){
        System.out.println(hm.peek());
            hm.remove();
    }
}
}
