package com.thread;

public class TwoThr extends Thread{
    public void run(){
        for(int i=1;i<=3;i++){
            System.out.println(Thread.currentThread().getName() + " " + i);


        }
    }
}
class MainM{
    public static void main(String[] args) {
        TwoThr t1=new TwoThr();
        TwoThr t2=new TwoThr();

        t1.start();
        t2.start();
    }
}
