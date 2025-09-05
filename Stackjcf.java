import java.util.*;
import java.util.Stack;


public class Stackjcf {
     

    public static void main(String args[]){
        Stack <Integer> ss = new Stack<>();
        ss.push(3);
        ss.push(1);
        ss.push(6);
        ss.push(1);
        pushatbottom(ss,9);
        while(!ss.empty()){
            System.out.print(ss.pop()+" ");
        }
    }

    public static void pushatbottom(Stack<Integer> ss,int data){

        if(ss.empty()){
            ss.push(data);
            return;
        }
        int top = ss.pop();
        pushatbottom(ss, data);
        ss.push(top);


    }
}
