package com.thread;

public class B extends Thread{
    public void run(){
        System.out.println("Thread is running for Class B");

        for(int i=1;i<=5;i++){
            System.out.println("B");
        }
    }
}
//class TestB{
//    public static void main(String[] args) {
//        B btest=new B();
//        btest.start();
//        int sum=0;
//        for(int i=1;i<=5;i++){
//            sum=sum+i;
//        }
//        System.out.println("Sum:"+sum);
//    }
//}
