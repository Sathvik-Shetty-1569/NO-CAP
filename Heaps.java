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
    }
}
