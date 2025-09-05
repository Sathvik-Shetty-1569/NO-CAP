import java.util.*;
import java.util.Stack;


public class Stackjcf {
     

    public static void main(String args[]){
        Stack <Integer> ss = new Stack<>();
        ss.push(3);
        ss.push(1);
        ss.push(6);
        ss.push(1);
        // pushatbottom(ss,9);
        // printstack(ss);

        System.out.println();
        // reversestring("abc");
        reversestack(ss);
        printstack(ss);
        int stock[] = {100,80,60,70,60,85,100};
        StackSpan(stock);
    }

    public static void StackSpan(int stock[]){
        int span[] = new int[stock.length];

        Stack<Integer> s = new Stack<>();

        span[0] = 1;
        s.push(0);

        for(int i = 1;i<stock.length;i++){

            int curr = stock[i];
            while(!s.isEmpty() && curr > stock[s.peek()]){
                s.pop();
            }

            if(s.isEmpty()){
                span[i] = i+1;
            }
            else{
            int highprevpos = s.peek();
            span[i] = i - highprevpos;
            }
            s.push(i);
        }

       for(int i = 0;i<span.length;i++){
        System.out.print(span[i]+" ");
       }
    }

    public static void printstack(Stack<Integer>ss){
         while(!ss.empty()){
            System.out.println(ss.pop()+" ");
        }
    }

    public static void reversestack(Stack<Integer> ss){

        if(ss.empty()){
            return ;
        }

        int top = ss.pop();
        reversestack(ss);
        pushatbottom(ss, top);
    }

    public static void reversestring(String ss){
        Stack <Character> st = new Stack<>();
        int i = 0;
        while(ss.length()>i){
            st.push(ss.charAt(i));
            i++;
        }
        StringBuilder r = new StringBuilder();
        while(!st.isEmpty()){
            r.append(st.pop());
        }
        ss = r.toString();
        System.out.println("Reverse String is "+ss);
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
