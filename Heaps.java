import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;


class Window implements Comparable<Window>{
    int indx;
    int num;

    public Window(int num, int indx){
        this.num = num;
        this.indx = indx;
    }

    public int compareTo(Window w2){
        return w2.num - this.num;
    }
}

class Soldiers implements Comparable<Soldiers>{
    int total;
    int indx;

    public Soldiers(int total,int indx){
        this.total = total;
        this.indx = indx;
    }

    @Override
    public int compareTo(Soldiers s2){
        if(this.total == s2.total){
            return this.indx - s2.indx;
        }else{
        return this.total - s2.total;
        }
    }

}




 class Students implements Comparable<Students>{
    String name ;
    int rollno;
    int rank;

    public Students(String name, int rollno, int rank){
        this.name = name;
        this.rollno = rollno;
        this.rank = rank;
    }

    @Override
    public int compareTo(Students s2){
        return this.rank - s2.rank;
    }

}


 class Cars implements Comparable<Cars>{
    int distance;
    int indx;

    public  Cars( int distance, int indx){
        this.indx = indx;
        this.distance = distance;
    }

    @Override
    public int compareTo(Cars c2){
        return this.distance - c2.distance;
    }

}

public class Heaps {
    public static void main(String args[]){
        PriorityQueue<Students> pq = new PriorityQueue<>(Comparator.reverseOrder());
        pq.add(new Students("Sathvik", 54, 95));
        pq.add(new Students("Swarnadeep",58,90));
        pq.add(new Students("Parth",12,90));

        while(!pq.isEmpty()){
            System.out.println(pq.peek().name+"->"+pq.peek().rollno+"->"+pq.peek().rank);
            pq.remove();
        }

        // HeapSort();
        // KCarsNearby();
        // ConnectNRope();        
        // WeakestSoldier();
        SlidingWindow();

    }

    public static void SlidingWindow(){
        int arr[] = {1,3,-1,-3,5,3,6,7};
        PriorityQueue<Window> pq = new PriorityQueue<>();
        int k = 3;
        ArrayList<Integer> res = new ArrayList<>();
        int n = arr.length-k+1;

        for(int i = 0;i<k;i++){
            pq.add(new Window(arr[i], i));
        }


        for(int i = k-1;i<arr.length;i++){
            while(pq.size()>0 && pq.peek().indx <= (i-k) ){
                pq.remove();
            }
            pq.add(new Window(arr[i], i));
            res.add(pq.peek().num);
        }

        System.out.println(res);
        

    }

    public static void WeakestSoldier(){
        int arr[][]={
            {1,0,0,0},
            {1,1,1,1},
            {1,0,0,0},
            {1,0,0,0}
        };
        PriorityQueue<Soldiers> pq = new PriorityQueue<>();

        for(int i = 0;i<arr.length;i++){
            int count = 0;
            for(int j = 0;j<arr.length;j++){
                if(arr[i][j] == 1){
                    count ++;
                }
            }
            int sum = count;
            pq.add(new Soldiers(sum, i));
        }
        int k = 2;
        for(int i = 0;i<k;i++){
            System.out.println(pq.remove().indx);
        }
    }

    public static void ConnectNRope(){
        int ropes []= {2,3,3,4,6};

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int i = 0;i<ropes.length;i++){
            pq.add(ropes[i]);
        }
        int cost = 0;
        while(pq.size()>1){

            int sum1 = pq.remove();
            int sum2 = pq.remove();
            

            int tsum = sum1+sum2;
            cost += tsum;
            pq.add(tsum);
        }

        System.out.println("Minimum Rope Cost is "+cost);
    }

    public static void KCarsNearby(){
        int points[][] = {{1,2},{1,4},{-2,5},{2,-4}};
        int k = 2;

        PriorityQueue<Cars> pq = new PriorityQueue<>();

        for(int i = 0;i<points.length;i++){
            int dist = (int)Math.sqrt(points[i][0] * points[i][0] + points[i][1]*points[i][1]);
            pq.add(new Cars(dist,i));
        }

        for(int i = 0;i<k;i++){
            System.out.println("C"+pq.peek().indx + "->"+pq.peek().distance);
            pq.remove();
        }
    }

    public static void heapify(int i, int size,int arr[]){

        int mid = i;
        int l = 2*i+1;
        int r = 2*i+2;

        if(l<size && arr[mid]<arr[l] ){
            mid = l;
        }
        if(r<size && arr[mid]<arr[r] ){
            mid = r;
        }

        if(i!=mid){
            int temp = arr[mid];
            arr[mid] = arr[i];
            arr[i] = temp;
            heapify(mid, size, arr);
        }

    }

    public static void HeapSort(){
        int arr[] = {1,2,5,3};
        int n = arr.length;
        for (int i = n/2;i>=0;i--){
            heapify(i,n,arr);
        }

        for(int i=n-1;i>0;i-- ){
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            heapify(0, i, arr);
        }

        for(int j = 0;j<arr.length;j++){
        System.out.println(arr[j]);
        }
    }
}
