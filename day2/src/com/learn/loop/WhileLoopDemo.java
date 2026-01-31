package com.learn.loop;

public class WhileLoopDemo {
    public  static void main(String[] args) {
        printNum();
    }
    public static void printNum(){
        int i = 1;
        while(i <= 100){
            System.out.println(i);
            i++;
        }
    }
}
