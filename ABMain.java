package com.thread;

public class ABMain {
    public static void main(String[] args) {


        A at = new A();
        B bt = new B();
        at.start();
        bt.start();
    }
}
