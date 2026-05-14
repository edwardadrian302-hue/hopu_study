package com.hp.test;

public class MyTest02 extends MyTest01{

    public static void  ok(){
        System.out.println("我是子类的静态方法");
    }
    public void ok1(){
        System.out.println("我是子类的普通方法");
    }

    public static void main(String[] args) {
        MyTest02 myTest01=new MyTest02();
        myTest01.ok1();
        myTest01.ok();
    }
}
