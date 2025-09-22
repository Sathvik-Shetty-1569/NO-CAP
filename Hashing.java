import java.util.*;
public class Hashing {
    public static void main(String args[]){
        HashMap<String, Integer> hm = new HashMap<>();
    //    operation(hm);
    //    itteratehashmap(hm);
        // Linkedlisthashmap();
        // treeMap();
        // MajorityElemente();
        // ValidAnagrams();
    }

    public static void ValidAnagrams(){
        String s = "care";
        String t = "race";
        int r = 0;
        HashMap<Character , Integer> hm=new HashMap<>(); 
        for(int i = 0;i<s.length();i++){
            char ch = s.charAt(i);
            hm.put(ch, hm.getOrDefault(ch,0)+1);
        }

        for(int i = 0;i<t.length();i++){
            char ch = t.charAt(i);
            if(hm.containsKey(ch)){
                hm.put(ch, hm.get(ch)-1);
            }else{
                r = 1;
                System.out.println("Invalid Anagrams");
                break;
            }
            if(hm.get(ch) == 0){
                hm.remove(ch);
            }
        }
        if(r == 0){
        if(hm.isEmpty()){
            System.out.println("Valid Anagrams");
        }else{
            System.out.println("Invalid Anagrams");
        }
    }
    }

    public static void MajorityElemente(){
        int nums[] = {1,2,3,2,4,2,4,5,3,2,4,2,1,2};
        int freq = nums.length/3;

        HashMap<Integer,Integer> hm = new HashMap<>();
        for(int i = 0;i<nums.length;i++){
            // hm.put(nums[i], hm.get(nums[i]) == null? 1 : hm.get(nums[i])+1);
            hm.put(nums[i], hm.getOrDefault(nums[i], 0)+1);
        }
        System.out.println(hm);
        Set<Integer> key = hm.keySet();

        for(Integer k : key){
            if(hm.get(k) > freq){
                System.out.println(k+"="+hm.get(k));
            }
        }
    }

    public static void treeMap(){
        TreeMap <String, Integer> tm = new TreeMap<>();
        tm.put("India", 140);
        tm.put("China", 130);
        tm.put("USA", 100);
        tm.put("Russia",200);
        System.out.println(tm);
    }

    public static void Linkedlisthashmap(){
        LinkedHashMap <String, Integer> hm = new LinkedHashMap<>();
        hm.put("India", 140);
        hm.put("China", 130);
        hm.put("USA", 100);
        hm.put("Russia",200);
        System.out.println(hm);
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
