package com.learn.loop;

public class ForeachLoopSDemo {
    public static void main(String[] args) {
       showForeachLoop();
    }

    public static void showForeachLoop(){
        int[] arr = {1,2,3,4,5};
        for(int i : arr){
            System.out.println(i);
        }

    }
}
