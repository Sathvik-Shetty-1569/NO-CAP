import java.util.*;
public class Hashing {
    public static void main(String args[]){
        HashMap<String, Integer> hm = new HashMap<>();
    //    operation(hm);
       itteratehashmap(hm);

    }

    public static void itteratehashmap(HashMap<String, Integer> hm){
        hm.put("China", 130);
        hm.put("India",140);
        hm.put("USA", 100);
        hm.put("Russia",200);

        Set<String> key = hm.keySet();
        for(String k: key){
            System.out.println("Key = "+k+"Value = "+hm.get(k));
        }
        
    }

    public static void operation(HashMap<String, Integer> hm){
        hm.put("China", 130);
        hm.put("India",140);
        hm.put("USA", 100);
        hm.put("Russia",200);
        System.out.println(hm);
        System.out.println(hm.get("India"));
        System.out.println(hm.remove("USA"));
        System.out.println(hm.size());
        System.out.println(hm.containsKey("Pak"));
        hm.clear();
        System.out.println(hm.isEmpty());
    }
}
