package com.thread;

public class PauseThread extends Thread{
    public void run(){
        for(int i=1;i<=5;i++){
            System.out.println(i);
            try{
                Thread.sleep(1000);
            }
            catch (InterruptedException e){
                System.out.println(e);
            }
        }

    }
}

class TestThread{
    public static void main(String[] args) {
        PauseThread p=new PauseThread();
        p.start();
        System.out.println("Execution using sleep");
    }
}
