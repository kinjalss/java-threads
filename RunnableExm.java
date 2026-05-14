package com.thread;

public class RunnableExm implements Runnable{
    public void run(){
        for(int i=0;i<5;i++){
            System.out.println("This is runnable");
        }
    }

}

class TestR{
    public static void main(String[] args) {
        RunnableExm re=new RunnableExm();
        Thread t=new Thread(re);
        t.start();

    }
}

//Thread methods
//join()
//
//Wait for another thread to finish.
//
//isAlive()
//
//Checks whether thread is running.

//https://chatgpt.com/share/69fb5a89-69b4-8320-9f01-603c240537cf