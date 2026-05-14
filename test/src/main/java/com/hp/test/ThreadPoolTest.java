package com.hp.test;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ThreadPoolTest {
    public static class MyRunnable implements Runnable{
        @Override
        public void run() {
            System.out.println(Thread.currentThread().getName());
        }
    }

    public void useCachedThreadPool(){
        //长度没有固定的连接池
        ExecutorService threadPool = Executors.newCachedThreadPool();
        for(int i=0;i<10;i++){
            //启动线程
            threadPool.execute(new MyRunnable());
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        //关闭线程池
        threadPool.shutdown();
    }


    public void useFixedThreadPool(){
        //长度固定的线程池
        ExecutorService pool = Executors.newFixedThreadPool(5);
        for(int i=0;i<10;i++){
            //启动线程
            pool.execute(new MyRunnable());
        }
        //关闭线程池
        pool.shutdown();
    }

    public void useSignalThreadPool(){
        //长度固定的线程池
        ExecutorService pool = Executors.newSingleThreadExecutor();
        for(int i=0;i<10;i++){
            //启动线程
            pool.execute(new MyRunnable());
        }
        //关闭线程池
        pool.shutdown();
    }

    public void useScheduledThreadPool(){
        //可调度的线程池
        ScheduledExecutorService pool = Executors.newScheduledThreadPool(5);
        //可以控制线程的执行时间和周期
        pool.scheduleAtFixedRate(new MyRunnable(),1,5, TimeUnit.SECONDS);
    }

    public static void main(String[] args) {
        ThreadPoolTest poolTest = new ThreadPoolTest();
        //没有长度限制
         poolTest.useCachedThreadPool();
         //poolTest.useCachedThreadPool();
        //固定长度
        //poolTest.useFixedThreadPool();
        //单个
        //poolTest.useSignalThreadPool();
        //可以调度的线程池
        poolTest.useScheduledThreadPool();
    }
}
