import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.*;

 

public class GreedyAlgorithm {

    public static class Jobs{
    int deadline;
    int id;
    int profit;

    Jobs(int id, int d, int p){
        this.profit = p;
        this.id = id;
        this.deadline =d;
    }
}
    public static void main(String args[]){

        int start [] = {1,3,0,5,8,5};
        int end [] = {2,4,6,7,9,9};
        SelectionCode(start, end);

        int weight []= {10,20,30};
        int value [] = {60,100, 120 };
        int W = 50;
        KnapSack(weight,value,W);

        int a[] = {2,4,6,3,0};
        int b[] = {7,3,4,1,5};
        absolutemindifference(a,b);

        int pairs[][] = {{5,24},{39,60},{5,28},{27,40},{50,90}};
        maxlenghtchair(pairs);

        Integer coins[] = {1,2,5,10,20,50,100,200,500,2000};
        int price = 256;
        indiancoins(coins,price);

        int jobsinfo[][] = {{4,10},{1,30},{1,40},{2,20}};
        jobschedule(jobsinfo);

        int n = 4;
        int m = 6;
        Integer vertical []={2,1,3,1,4};
        Integer horizontal [] = {4,1,2};
        chocolate(n, m, vertical, horizontal);

        String str = "LRRRRLLRLLRL";
        int l = str.length();
        maximumBalanced(str, l);
        System.out.println(kthodd(-10, 10, 5));
        smallestlexicograpghic(44, 6);
    }

    public static void smallestlexicograpghic(int sum, int n){
        char arr[] = new char[n];
        Arrays.fill(arr,'a');

        for(int i = n-1;i>=0;i--){
            sum -= i;
            if(sum >=0){
            if(sum >= 26){
                arr[i] = 'z';
                sum -= 26;
            }else{
                arr[i] = (char) (97+ sum-1);
                sum -= arr[i] - 'a' +1; 
            }
        }
        else{
            break;
        }
            sum+= i;
        }
            System.out.println(Arrays.toString(arr));

    }

    public static int kthodd(int L, int R, int k){
        if(k < 0){
            return 0;
        }
        if((R&1) > 0){
            int count =(int) Math.ceil(R-L+1)/2;
            if (k > count){
            return 0;
            }
            else{
                return (R-2*k+2);
            }
        }
        else{
            int count = (R-L+1)/2;
            if (k > count){
            return 0;
            }
            else{
                return (R-2*k+1);
            }
        }
    }

    public static void maximumBalanced(String str, int n){
        int r = 0, l= 0, ans = 0;
        for(int i = 0;i<n;i++){
            if(str.charAt(i) == 'L'){
                l++;
            }
            else if(str.charAt(i)=='R'){
                r++;
            }

            if(l==r){
                ans++;
            }
        }
        System.out.println("Maximum Balanced is "+ans);
    }

    
    public static void chocolate(int n, int m, Integer[] vertical, Integer[] horizontal){

        Arrays.sort(vertical, Comparator.reverseOrder());
        Arrays.sort(horizontal, Comparator.reverseOrder());

        int h = 0,v = 0;
        int hp = 1, vp = 1;
        int cost = 0;
        while(h < horizontal.length && v< vertical.length ){
            if(vertical[v]<horizontal[h]){
                cost += (horizontal[h] * vp);
                h++;
                hp++;
            }
            else{
                cost += (vertical[v] * hp);
                v++;
                vp++;
            }
        }

        while(h<horizontal.length){
            cost+= (horizontal[h] * vp);
            h++;
        }
        while(v<horizontal.length){
            cost += (vertical[v] * hp);
            v++;
        }

        System.out.println("The Final minimum cost for cutting the Chocolate is "+cost);

    }

    public static void jobschedule(int [][] jobsinfo){
        ArrayList<Jobs> jobtable = new ArrayList<>();

        for(int i = 0;i<jobsinfo.length;i++){
            jobtable.add(new Jobs(i, jobsinfo[i][0], jobsinfo[i][1]));
        }

        Collections.sort(jobtable, (a,b)-> b.profit-a.profit);

        int maxprofit=0;
        int time = 0;
        ArrayList<Integer>seq = new ArrayList<>();
        for(int i = 0;i<jobtable.size();i++){
            Jobs newjob = jobtable.get(i);
            if(time< newjob.deadline){
                maxprofit += newjob.profit;
                seq.add(newjob.id);
                time++;
            }
        }
        System.out.println("Max Profit is "+maxprofit);
        System.out.println("Sequenc of scheduling is "+seq);
    }

    public static void indiancoins(Integer coins[],int price){
        Arrays.sort(coins, Comparator.reverseOrder());
        
        ArrayList<Integer> maxcoin = new ArrayList<>();
        int count = 0;
        for(int i = 0;i<coins.length;i++){
            if(coins[i]<=price){
                    price = price - coins[i];
                    maxcoin.add(coins[i]);
                    count++;
                }
            
        }
        System.out.println("Maximum coin is "+count);
        System.out.println(maxcoin);
    }

    public static void maxlenghtchair(int pairs[][]){


        Arrays.sort(pairs,Comparator.comparingDouble(o->o[1]));

        int chainLen = 1;
        int chainLast = pairs[0][1];
        for(int i = 1;i<pairs.length;i++){
            if(chainLast > pairs[i][0]){
                chainLast = pairs[i][1];
                chainLen++;
            }
        }
        System.out.println("Max Lenght of chain = "+chainLen);
    }



    public static void absolutemindifference(int a[], int b[]){
        Arrays.sort(a);
        Arrays.sort(b);
        int min = 0;
        for(int i = 0;i<a.length;i++){
            min += Math.abs(a[i] - b[i]);
        }
        System.out.println(min);
    }



    public static void SelectionCode(int start[], int end[]){

        int activity [][] = new int [start.length][3];
        for(int i = 0;i<start.length;i++){
            activity[i][0] =i;
            activity[i][1] = start[i];
            activity[i][2] = end[i];

        }

        Arrays.sort(activity,Comparator.comparingDouble(o -> o[2]));
        int max = 0;
        ArrayList<Integer> ans = new ArrayList<>();

max = 1;
ans.add(activity[0][0]);
int lastEnd = activity[0][2];

for(int i = 1;i<activity.length;i++){
    if(activity[i][1]>=lastEnd){
        max++;
        ans.add(activity[i][0]);
        lastEnd = activity[i][2];
    }
}

System.out.println("Maximum Activity is "+max);
for(int i = 0;i<ans.size();i++){
    System.out.print("A"+ans.get(i)+" ");
}
System.out.println();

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
