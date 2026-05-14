package com.hp.test;

public class ThreadTest extends Thread {
    @Override
    public void run() {
        System.out.println("继承Thread:"+Thread.currentThread().getName());
    }
}
