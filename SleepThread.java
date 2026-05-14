package com.thread;

public class SleepThread extends Thread{
    public void run(){
        for(int i=0;i<=3;i++){
            System.out.println(i);
            try{
                Thread.sleep(1000);
            }catch (Exception e){}
        }
    }
}
class SleepMain{
    public static void main(String[] args) {
        SleepThread st=new SleepThread();
        st.start();
    }
}
//prints 0-- thread stops for 1 second then i=2
//is 2 less than 3 ,yes then print 2..wait for 1 sec
//Important: What Thread.sleep(1000) does
//
//👉 It tells the thread:
//
//        🛑 “Pause for 1000 milliseconds (1 second)”
//
//So:
//
//Print 1 → wait
//Print 2 → wait
//Print 3 → wait