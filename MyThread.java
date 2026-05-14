package com.thread;
//Multithreading--doing multiple tasks at once in a program
//example:playing music,chatting with friend,studying
//a thread is like a worker in the program
public class MyThread extends Thread{
    public void run(){
        System.out.println("Thread is running");
    }
}
class Main{
    public static void main(String[] args) {
        MyThread t=new MyThread();
        t.start();//starts the thread
    }
}

//🔹 Without Multithreading
//
//If you don’t use threads:
//
//Task 1 finishes → then Task 2 starts → then Task 3
//
//        👉 This is slow 😴
//
//        🔹 With Multithreading
//Task 1, Task 2, Task 3 run together
//
//👉 This is fast and efficient 🚀
