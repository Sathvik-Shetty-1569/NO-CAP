import java.util.*;
import java.util.LinkedList;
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

    public static void findneightbour(int v , ArrayList<Edge>[] vertices){
        System.out.print("The neighbour of "+v+" = [ ");
        for(int i = 0;i<vertices[v].size();i++){
            Edge e = vertices[v].get(i);
            System.out.print(e.dest+" ");
        };
        System.out.println("]");
    }

    public static void creategraph(ArrayList<Edge> []vertices){
          for(int i = 0;i<vertices.length;i++){
            vertices[i] = new ArrayList<>();
        }

        vertices[0].add(new Edge(0, 1, 1));
        vertices[0].add(new Edge(0, 2, 1));
        
        vertices[1].add(new Edge(1, 0, 1));
        vertices[1].add(new Edge(1, 3, 1));
        
        vertices[2].add(new Edge(2, 0, 1));
        vertices[2].add(new Edge(2, 4, 1));

        vertices[3].add(new Edge(3, 1, 5));
        vertices[3].add(new Edge(3, 4, 3));
        vertices[3].add(new Edge(3, 5, 1));

        vertices[4].add(new Edge(4, 2, 5));
        vertices[4].add(new Edge(4, 3, 5));
        vertices[4].add(new Edge(4, 5, 5));

        vertices[5].add(new Edge(5, 3, 5));        
        vertices[5].add(new Edge(5, 4, 5));
        vertices[5].add(new Edge(5, 6, 5));

        vertices[6].add(new Edge(6, 5, 1));
    }

    public static void bfs(ArrayList<Edge>[]vertices){

        boolean visit[] = new boolean[vertices.length];
        for(int i = 0;i<vertices.length;i++){
            if(!visit[i]){
                bfsutil(vertices,visit,i);
            }
        }
    }


    public static void bfsutil(ArrayList<Edge> [] vertices, boolean visit[], int curr){
        Queue<Integer> q = new LinkedList<>();
        
        while(!q.isEmpty()){
            int curr2 = q.remove();
            if(!visit[curr2]){
                System.out.print(curr2+" ");
                visit[curr2] = true;
                for(int i =0;i<vertices[curr2].size();i++){
                    Edge e = vertices[curr2].get(i); 
                        if(!visit[e.dest]) {
                            q.add(e.dest);
                        }
                }
                
            }
        }
    }
    public static void dfs(ArrayList<Edge> vertices[]){
        boolean visit[] = new boolean[vertices.length];
        for(int i =0;i<visit.length;i++){
            if(!visit[i]){
            dfsutil(i, vertices, visit);
        }

    }
    }

    public static void dfsutil(int curr, ArrayList<Edge> vertices[], boolean visit[]){
        visit[curr] = true;
        System.out.print(curr+" ");

        for(int i = 0;i<vertices[curr].size();i++){
            Edge e = vertices[curr].get(i);
            if(!visit[e.dest]){
                dfsutil(e.dest, vertices, visit);
            }
        }
    }

    public static boolean haspath(ArrayList<Edge> vertices[], boolean visit[], int src , int dest){
        if(src == dest){
            return true;
        }
        visit[src] = true;
        for(int i = 0;i<vertices[src].size();i++){
            Edge e = vertices[src].get(i);
            if(!visit[e.dest] && haspath(vertices, visit, e.dest, dest)){
                return true;
            }
        }
        return false;
    }

    public static boolean cycledetection(ArrayList<Edge>vertices[]){
        boolean visit[] = new boolean[vertices.length];
        for(int i =0;i<vertices.length;i++){
            if(!visit[i] ){
                if(dfscycledetection(vertices,visit,i,-1)){
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean dfscycledetection(ArrayList<Edge>vertices[],boolean visit[], int curr, int pr){
        visit[curr] = true;

        for(int i = 0;i<vertices[curr].size();i++){
            Edge e = vertices[curr].get(i);
            if(!visit[e.dest] && dfscycledetection(vertices, visit, e.dest, curr) ){
                return true;
            }
            else if(visit[e.dest] && e.dest!=pr){
                return true;
            }

        }
        return false;
    }
    public static void main(String args[]){
        int V = 7;
        ArrayList<Edge> [] vertices = new ArrayList[V];
        creategraph(vertices);
        findneightbour(1,vertices);
        bfs(vertices);
        dfs(vertices);
        System.out.println();
        
        System.out.println(haspath(vertices, new boolean[V], 0, 5));
        cycledetection(vertices);


        



    }
}
