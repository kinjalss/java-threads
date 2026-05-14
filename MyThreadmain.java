package com.thread;

public class MyThreadmain extends Thread{
    public void run(){
        System.out.println("Thread is running");
    }

}
class Test {
    public static void main(String[] args) {
        MyThreadmain m=new MyThreadmain();//creates new thread for Mythreadmain
        m.start();//new thread runs everything of Mythreadmain
        System.out.println("This is main method");

    }
}
