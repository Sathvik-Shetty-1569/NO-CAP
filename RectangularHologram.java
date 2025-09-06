import java.util.Stack;
public class RectangularHologram {
    public static void main(String args[]){
        int hologram[] = {2,1,5,6,2,3};
        maxrectangulararea(hologram);
    }

    public static void maxrectangulararea(int arr[]){

        Stack<Integer> sr = new Stack<>();
        int []sra = new int [arr.length];
        int [] sla = new int [arr.length];
        int n = arr.length;

        for(int i = arr.length-1;i>=0;i--){
            
            while(!sr.isEmpty() && arr[i] <= arr[sr.peek()]){
                sr.pop();
            }
            if(sr.isEmpty()){
                sra[i] = n;
            }
            else{
                sra[i] = sr.peek();
            }
            sr.push(i);
        }



        Stack<Integer> sl = new Stack<>();
        
        for(int i = 0;i<arr.length;i++){
            
            while(!sl.isEmpty()&& arr[i] <= arr[sl.peek()]){
                sl.pop();
            }
            if(sl.isEmpty()){
                sla[i] = -1;
            }
            else{
                sla[i] = sl.peek();
            }
            sl.push(i);
        }
        int area = 0;
        for(int i = 0;i<arr.length;i++){

            int sum = arr[i] * (sra[i] - sla[i] -1);

            if(area<sum){
                area = sum;
            }

        }

System.out.println("The Max Area of Rectangle is "+area);
    }
}
