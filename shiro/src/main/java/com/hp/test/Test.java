package com.hp.test;

import java.util.concurrent.ExecutionException;

public class Test {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
//        ThreadTest threadTest = new ThreadTest();
//        threadTest.start();

//        RunnableTest runnableTest = new RunnableTest();
//        Thread thread=new Thread(runnableTest);
//        thread.start();

//        FutureTask futureTask = new FutureTask<>(new CallableTest());
//        Thread thread = new Thread(futureTask);
//        thread.start();
//        Object o = futureTask.get();
//        System.out.println(o);


        LockTest lockTest1=new LockTest();
        lockTest1.setName("张三");
        Thread thread=new Thread(lockTest1);
        thread.start();
        LockTest lockTest2=new LockTest();
        lockTest2.setName("李四");
        Thread thread1=new Thread(lockTest2);
        thread1.start();


    }
}
