import java.util.*;
public class Graph {

    static class Edge{
        int src;
        int dest;
        int wgt;
        Edge(int src, int dest, int wgt){
            this.src  = src;
            this.dest = dest;
            this.wgt = wgt;
        }
    }
    public static void main(String args[]){
        ArrayList<Edge> [] vertices = new ArrayList[4];
        
        for(int i = 0;i<vertices.length;i++){
            vertices[i] = new ArrayList<>();
        }

        vertices[0].add(new Edge(0, 1, 5));
        
        vertices[1].add(new Edge(1, 2, 1));
        vertices[1].add(new Edge(1, 3, 3));
        
        vertices[2].add(new Edge(2, 1, 1));
        vertices[2].add(new Edge(2, 3, 1));
        vertices[2].add(new Edge(2, 4, 2));

        vertices[3].add(new Edge(3, 1, 3));
        vertices[3].add(new Edge(3, 2, 1));

        for(int i = 0;i<vertices[1].size();i++){
            Edge e = vertices[1].get(i);
            System.out.println(e.dest);
        }

    }
}
