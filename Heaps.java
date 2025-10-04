import java.util.Comparator;
import java.util.PriorityQueue;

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
        KCarsNearby();
        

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
