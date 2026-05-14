package com.hp.test;

public class RunnableTest implements Runnable{
    @Override
    public void run() {
        System.out.println("实现接口Runnable:"+Thread.currentThread().getName());
    }
}
