package com.learn.loop;
/**
  do...while循环和while循环的区别
 do...while循环至少会执行一次
 do...while循环的判断条件是在循环体之后执行的
 */
public class DoWhileLoopDemo {
    public static void main(String[] args){

    }
    public static void printEvenSum(){
        int sum = 0;
        int i = 1;
        do{
            if(i % 2 == 0){
                sum += i;
            }
            i++;
        }while(i <= 100);
        System.out.println(sum);
    }
}
