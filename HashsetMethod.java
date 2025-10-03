import java.util.*;

public class HashsetMethod{
    public static void main(String args[]){
        // itterator();
        // linkedhashset();
        // treeset();
        // distinctelement();
        // unionandintersection();
        // itinearyTicket();
        // largestsubarraysumupto0();
        // subarraysumequaltok();
        arrayofpositionoftarget();

    }

    public static void arrayofpositionoftarget(){
        HashMap<Integer,Integer> hm = new HashMap<>();
        hm.put(0,0);
        int t = 9;

        int arr [] = {2,7,11,15};
        int sum = 0;
        int result[] = new int[2];
        for(int i = 0;i<arr.length;i++){
            sum += arr[i];
            hm.put(sum,i);

            if(hm.containsKey(t-arr[i])){
                result[1] = hm.get(sum);
                result[0] = hm.get(sum-arr[i]);
            }
        }
        System.out.println(Arrays.toString(result));
    }

    public static void subarraysumequaltok(){
        int arr []= {10, 2, -2, -20,10};
        int k = -10;
        HashMap<Integer,Integer> map = new HashMap<>();
        int sum = 0;
        int ans = 0;
        map.put(0,1);
        for(int j = 0;j<arr.length;j++){
            sum += arr[j];
            if(map.containsKey(sum - k)){
                ans += map.get(sum-k);
            }else{
                map.put(sum, map.getOrDefault(sum, 0)+1);
            }
        }

        System.out.println("The total subarray that equals to "+k+" is "+ans);

    }

    public static void largestsubarraysumupto0(){
        HashMap<Integer,Integer> map = new HashMap<>();
        int arr[] = {15,-2,2,-8,1,7,-15,10,23};

        int sum = 0;
        int len = 0;
        map.put(0,0);
        for(int j = 0;j<arr.length;j++){
            sum += arr[j];
            if(map.containsKey(sum)){
                len = Math.max(len, j-map.get(sum));
            }else{
                map.put(sum, j);
            }
        }

        System.out.println("The lenght of Largest subarray with sum = 0 is "+len);

    }

    public static void itinearyTicket(){
        HashMap<String,String> map = new HashMap<>();
        map.put("Chennai", "Delhi");
        map.put("Mumbai","Banglore");
        map.put("Banglore","Chennai");
        HashMap<String,String> Revmap = new HashMap<>();


        String start = "";
        for(String e : map.keySet()){
           Revmap.put(map.get(e), e);
        }


        for(String e : map.keySet()){
           if(!Revmap.containsKey(e)){
            start = e;
           }
        }

        for(String e: map.keySet()){
            System.out.print(start);
            System.err.println("->"+map.get(start));
            start = map.get(start);
        }


    }

    public static void unionandintersection(){
        HashSet<Integer> elements = new HashSet<>();
        int arr1[] = {2,3,9};
        int arr2[] = {4,6,4,1,9};

        for(Integer e: arr1 ){
            elements.add(e);
        }
        for(Integer e: arr2){
            elements.add(e);
        }
        System.out.println("Union Elements are "+elements.size());

        elements.clear();

        for(Integer e: arr1 ){
            elements.add(e);
        }
        int count = 0;
        for(Integer e: arr2){
            if(elements.contains(e)){
                count++;
                elements.remove(e);
            }
        }
        System.out.println("Intersection Elements are "+ count);

    }

    public static void distinctelement(){
        HashSet<Integer> element = new HashSet<>();
        int arr[] = {4,3,5,7,2,6,8,3,2,7,9,5};

        for(Integer e: arr){
            element.add(e);
        }

        System.out.println("The Total Distinct element are "+element.size());

    }
    public static void treeset(){
        TreeSet<String> city = new TreeSet<>();
        city.add("Mumbai");
        city.add("Panvel");
        city.add("Banglore");

        for(String e:city ){
            System.out.println(e);
        }
    }
    public static void linkedhashset(){
        LinkedHashSet<String> city = new LinkedHashSet<>();
        city.add("Mumbai");
        city.add("Panvel");
        city.add("Banglore");

        for(String e : city){
            System.out.println(e);
        }
    }
    public static void itterator(){
        HashSet<String> city = new HashSet<>();
        city.add("Mumbai");
        city.add("Panvel");
        city.add("Banglore");
        Iterator i = city.iterator();

        while(i.hasNext()){
            System.out.println(i.next()); //return the next element and iterator traverse to the next element
        }
    }
}