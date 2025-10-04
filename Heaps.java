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

        HeapSort();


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
