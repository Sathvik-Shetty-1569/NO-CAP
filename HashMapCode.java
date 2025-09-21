import java.util.*;
import java.util.LinkedList;
public class HashMapCode {

    static class HashMap<K,V> {

        private class Node {
            K key;
            V value;

            public Node(K key, V value){
                this.key = key;
                this.value = value;
            }
        }

        private int N;
        private int n;
        private LinkedList<Node>buckets[];

        @SuppressWarnings("unchecked")

        public HashMap(){
            N = 4;
            buckets = new LinkedList[N];
            for(int i = 0;i<N;i++){
                this.buckets[i] = new LinkedList<>();
            }
        }

        public int hashing(K key){
            int bi = key.hashCode();
            return Math.abs(bi) % N;
           
        }

        public int SearchKey(K key, int bi){

            LinkedList<Node> ll = buckets[bi];
            int di = 0;
            for(int i = 0;i<ll.size();i++){
                Node node = ll.get(i);
                if(key == node.key){
                    return di;
                }
                di++;
            }
            return -1;
        }
        public void put(K key, V value){
            int bi = hashing(key);
            int di = SearchKey(key, bi);

            if(di != -1){
                Node node = buckets[bi].get(di);
                node.value = value;
            }else{
                buckets[bi].add(new Node(key, value));
                n++;
            }
            double lambda = (double)n/N;
            if(lambda>2.0){
                rehashing();
            }
        }

        public void rehashing(){
            LinkedList<Node> oldBucket[] = buckets;
            N = N*2;
            buckets = new LinkedList[N];

            for(int i = 0;i<buckets.length;i++){
                buckets[i] = new LinkedList<>();
            }

            for(int i = 0;i<oldBucket.length;i++){
                LinkedList<Node> ll = oldBucket[i];
                for(int j = 0;j<ll.size();j++ ){
                    Node node = ll.remove();
                    put(node.key, node.value);
                }
            }
        }

        public boolean containskey(K key){
            int bi = hashing(key);
            int di = SearchKey(key, bi);

            if(di != -1){
                return true;                
            }else{
                return false;
            }
        }

        public V get(K key){
            int bi = hashCode();
            int di = SearchKey(key, bi);

            if(di != -1){
                Node node = buckets[bi].get(di);
                return node.value;
            }else{
               return null;
            }
        }

        public V remove(K key){
             int bi = hashCode();
            int di = SearchKey(key, bi);

            if(di != -1){
                Node node = buckets[bi].remove(di);
                n--;
                return node.value;
            }else{
               return null;
            }
        }

        public ArrayList<K> keyset(){
            ArrayList<K> keys = new ArrayList<>();

            for(int i = 0;i<buckets.length;i++){
                LinkedList <Node> ll = buckets[i];
                for(Node n : ll){
                    keys.add(n.key);
                }
            }
            return keys;
        }
    }
    public static void main(String args[]){
        HashMap<String, Integer> hm = new HashMap<>();
        hm.put("India", 150);
        hm.put("China", 140);

        ArrayList<String> keys = hm.keyset();
        for(String key : keys){
            System.out.println(key);
        }

    }
}
