import java.util.*;
public class ArrayListds {
    public static void main(String args[]){
        // Operation();
        // printarraylist();
        // reversearraylist();
        // maximumnumber();
        // Arraylist2D();
        MostwaterinContainer();
    }

    public static void MostwaterinContainer(){
        ArrayList<Integer> height = new ArrayList<>();
        height.add(1);
        height.add(8);
        height.add(6);
        height.add(2);
        height.add(5);
        height.add(4);
        height.add(8);
        height.add(3);
        height.add(7);
        

        // ArrayList<Integer> left = new ArrayList<>();
        // left.add(0,height.get(0));
        // for(int i = 1;i<height.size();i++){
        //     left.add(i,Math.max(left.get(i-1), height.get(i)));
        // }
        // System.out.println(left);

        // int n = height.size();

        // ArrayList<Integer> right = new ArrayList<>(Collections.nCopies(n, 0));
        // right.set(n-1, height.get(n-1)) ;
        // for(int i = n-2;i>=0;i--){
        //     right.set(i,Math.max(right.get(i+1), height.get(i)));
        // }
        // System.out.println(right);

        int max = Integer.MIN_VALUE;
            for(int i = 0 ;i<height.size()-1;i++){
                int sum = 0;
                for(int j = i+1; j<height.size();j++){
                    sum = Math.min(height.get(i), height.get(j)) * (j-i);
                }
                if(sum > max){
                    max = sum;
                }
            }

            System.out.println("Maximum water in the container is "+max);


    }

    public static void Arraylist2D(){
        ArrayList<ArrayList<Integer>> mainList = new ArrayList<>();
        ArrayList<Integer> list1 = new ArrayList<>();
         ArrayList<Integer> list2 = new ArrayList<>();

         for(int i = 1;i<10;i++){
            list1.add(i*2);
            list2.add(i*3);

         }
         mainList.add(list1);
         mainList.add(list2);
         System.out.println(mainList);

         for(int i = 0;i<mainList.size();i++){
            ArrayList<Integer> currlist = mainList.get(i);
            for(int j = 0;j<currlist.size();j++){
                System.out.print(currlist.get(j)+" ");
            }
            System.out.println();
         }

    }

    public static void maximumnumber(){
          ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(0,9);
        list.add(1);
        list.add(2);
        list.add(3);

        int max = Integer.MIN_VALUE;

           for(int i = 0;i<list.size();i++){
            if(list.get(i)>max){
                max = list.get(i);
            }
        }
        System.out.println("Maximum value in the Arraylist is "+max);

    }

    public static void Operation(){
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(0,9);
        System.out.println(list);
        System.out.println(list.get(1));
        System.out.println(list.contains(9));
        list.remove(1);
        list.set(1,3);
        System.out.println(list);
        System.out.println(list.size());
        Collections.sort(list);
        Collections.sort(list,Collections.reverseOrder());
    }

    public static void reversearraylist(){
         ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(0,9);
        list.add(1);
        list.add(2);
        list.add(3);
        System.out.println(list);
        for(int i = list.size()-1;i>=0;i--){
            System.out.print(list.get(i)+" ");
        }
    }
    public static void printarraylist(){
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        
        for(int i = 0;i<list.size();i++){
            System.out.print(list.get(i)+" ");
        }

        
    }
}
