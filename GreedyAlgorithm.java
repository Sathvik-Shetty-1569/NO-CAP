import java.util.Arrays;
import java.util.Comparator;

public class GreedyAlgorithm {
    public static void main(String args[]){
        int weight []= {10,20,30};
        int value [] = {60,100, 120 };
        int W = 50;
        KnapSack(weight,value,W);
        
    }

    public static void KnapSack(int weight[], int value[],int W){
        double ratio[][] = new double [value.length][2];

        for(int i = 0;i< value.length;i++){
            ratio[i][0] = i;
            ratio[i][1] = value[i]/(double)weight[i];
        }

        Arrays.sort(ratio, Comparator.comparingDouble(o -> o[1]));

        int capacity =W;
        double finalvalue = 0;
        for(int i = ratio.length-1;i>=0;i--){
            int l = (int)ratio[i][0];
            if(capacity >= weight[l]){
                capacity -= weight[l];
                finalvalue += value[l];
            }
            else{
                finalvalue += ratio[i][1]*capacity;
                capacity = 0;
                break;
            }
        }
        System.out.println("The Maximum value in KnapSack is "+ finalvalue);
    }
}
