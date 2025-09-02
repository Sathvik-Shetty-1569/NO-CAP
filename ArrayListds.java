import java.util.*;
public class ArrayListds {
    public static void main(String args[]){
        // Operation();
        // printarraylist();
        // reversearraylist();
        // maximumnumber();
        // Arraylist2D();
        // MostwaterinContainer();
        // MostwarterinContainer2pointer();
        // pairSum();
        // pairSum2();
        // rotatedpairsum();
        // monotonic();
        // frequentnumber();
        // findlonely();
        beautifularray();
  
    }

    public static void beautifularray(){
        int n = 4;

        ArrayList<Integer> ans = new ArrayList<>();
            ans.add(1);
        for(int i = 2;i<=n;i++){
            ArrayList <Integer> temp = new ArrayList<>(); 
            for(Integer e : ans){
                if(2*e<=n){
                    temp.add(2*e);
                }}
                for(Integer e : ans){
                if(2*e-1<=n){
                    temp.add(2*e-1);
                }
            }

            ans = temp;

        }

        System.out.println(ans);
    }

    public static void findlonely(){
         ArrayList<Integer> arr = new ArrayList<>();
        arr.add(3);
        arr.add(5);
        arr.add(4);
        arr.add(3);
        arr.add(0);
        
        Collections.sort(arr);
        System.out.println(arr);
        int n = arr.size();


        ArrayList<Integer> list = new ArrayList<>();

              for(int i = 1;i<arr.size()-1;i++){
            if(arr.get(i-1)+1 < arr.get(i) && arr.get(i) + 1 < arr.get(i+1)){
                list.add(arr.get(i));
            }
        }

            if(arr.size() ==1){
                list.add(arr.get(0));
            }

            if(arr.size() > 1){
                if(arr.get(0)+1<arr.get(1)){
            list.add(arr.get(0));
                }
                if(arr.get(n-2)+1<arr.get(n-1)){
                    list.add(arr.get(n-1));
                }
        }
       
    
     System.out.println(list);
    }

    public static void frequentnumber(){
     ArrayList<Integer> arr = new ArrayList<>();
        arr.add(3);
        arr.add(5);
        arr.add(4);
        arr.add(3);
        arr.add(5);
        arr.add(3);
        arr.add(4);

        int key = 3;

        int result [] = new int [1000];

        for(int i = 0;i<arr.size()-1;i++){
            if(arr.get(i) == key){
            result[arr.get(i+1)-1]++;
            }
        }

        int max = Integer.MIN_VALUE;
        int ans = 0;
        for(int i = 0;i<result.length;i++){
            if(max < result[i]){
                max = result[i];
                ans = i+1;

            }
        }

        System.out.println("Frequent Following number is "+ans);

    }

    public static void monotonic(){
         ArrayList<Integer> arr = new ArrayList<>();
       
        arr.add(5);
        arr.add(5);
        arr.add(4);
        arr.add(3);

        boolean inc = true;
        boolean dec = true;
        for(int i = 0;i<arr.size()-1;i++){
            if(arr.get(i)> arr.get(i+1)){
                inc = false;
            }
            else if(arr.get(i)<arr.get(i+1)){
                dec = false;
            }

        }

        System.out.println(inc||dec);

        


    }

    public static void rotatedpairsum(){
     ArrayList<Integer> height = new ArrayList<>();
       
        height.add(4);
        height.add(5);
        height.add(6);
        height.add(7);
        height.add(8);
        height.add(1);
        height.add(2);
        height.add(3);
        int n = height.size();
        int target = 8;
       

        int b = 0;

        for(int i = 0;i<n;i++){
            if(height.get(i)>height.get(i+1)){
                b = i+1;
                break;
            }
        }

         int l = b;
        int r = b-1;

        while (l!= r) {

            int sum = height.get(l)+ height.get(r);

              if(sum == target){
                System.out.println("The pairs are "+height.get(l) +" and "+ height.get(r));
            }

            if(height.get(l) + height.get(r)< target){
                l++;
            }
            else{
                r--;
            }

            if(l == n){
                l = 0;
            }
             if(r < 0){
                r = n-1;
             }


        }
    }

    public static void pairSum2(){

         ArrayList<Integer> height = new ArrayList<>();
        height.add(1);
        height.add(2);
        height.add(3);
        height.add(4);
        height.add(5);
        height.add(6);
        height.add(7);
        height.add(8);
        int n = height.size();
        int target = 8;
        int l = 0;
        int r = n-1;

        while(l<r){

            int sum = height.get(l)+ height.get(r);

            if(sum == target){
                System.out.println("The pairs are "+height.get(l) +" and "+ height.get(r));
            }

            if(height.get(l) + height.get(r)< target){
                l++;
            }
            else{
                r--;
            }
            
        }



    }

    public static void pairSum(){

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
                
        int n = height.size();
        int target = 8;


        for(int i = 0;i<n-1;i++ ){

            for(int j = i+1;j<n;j++){
                int sum = height.get(i) + height.get(j);
                if(target == sum){
                    System.out.println("The pairs are "+height.get(i) +" and "+ height.get(j));
                    break;
                }
            }
        }

    }

     public static void MostwarterinContainer2pointer(){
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

        int n = height.size();
        int l = 0;
        int r = n-1;
        int max = Integer.MIN_VALUE;

        while(l < r){

            int h = Math.min(height.get(l), height.get(r));
            int container = h * (r-l);

            if(max < container){
                max = container;
            }
            if(height.get(l)> height.get(r)){
                r--;
            }
            else{
                l++;
            }

        }
                    System.out.println("Maximum water in the container is "+max);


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
