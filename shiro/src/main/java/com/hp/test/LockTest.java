package com.hp.test;

public class LockTest implements Runnable{
    private String name;
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        //Lock lock=new ReentrantLock();
        //lock.lock();
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        try {
            for(int i=0;i<10;i++){
                System.out.println(name+"第"+i+"个");
            }
        } finally {
            //lock.unlock();
        }
    }
}
