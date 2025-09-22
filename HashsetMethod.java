import java.util.*;

public class HashsetMethod{
    public static void main(String args[]){
        // itterator();
        // linkedhashset();
        // treeset();
        // distinctelement();
        unionandintersection();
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