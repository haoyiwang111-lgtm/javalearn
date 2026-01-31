package com.learn.loop;

public class ForLoopDemo {
    public static void main(String[] args) {
       printEvenSum();
        }
   // 定义一个方法，使用for循环，打印1-100的偶数和
    public static void printEvenSum(){
        int sum = 0;
        for(int i = 1; i <= 100; i++){
            if(i % 2 == 0){
                sum += i;
            }
        }
        System.out.println(sum);
    }

}
