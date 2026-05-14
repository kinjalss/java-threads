package com.thread;

public class A extends Thread{
    public void run(){
        System.out.println("Thread is running for Class A");

        for(int i=0;i<5;i++){
            System.out.println("A");
        }
    }

}
//class TestA{
//    public static void main(String[] args) {
//        A atest=new A();
//        atest.start();
//        System.out.println("Main method for A");
//    }
//}
