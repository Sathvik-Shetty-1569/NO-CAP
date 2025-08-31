public class trappingwater {
    public static void main(String args[]){

        int arr []= {4,2, 0,6,3,2,5};
        int n = arr.length;
        int rightmax[] = new int[n];
        int leftmax[] = new int[n];

        leftmax[0] = arr[0];
        for(int i = 1;i<n-1;i++){
            leftmax[i] = Math.max(arr[i], leftmax[i-1]);
        }

        rightmax[n-1] = arr[n-1];
        for(int i=n-2;i>=0;i--){
            rightmax[i] = Math.max(rightmax[i+1], arr[i]);
        }

        int trappingwater = 0;
        for(int i = 0;i<n-1;i++){
            int waterlevel = Math.min(rightmax[i], leftmax[i]);
            trappingwater = trappingwater + (waterlevel - arr[i]);
        }

        System.out.println("Sum of Trapped Water is "+ trappingwater);

    }
}
