package com.hp.test;

public class MyTest01 {

        public static void main(String[] args) {
            int num = Integer.MIN_VALUE;
            System.out.println(num);
            System.out.println(num==Integer.MAX_VALUE+1);
            if (num < 0 && num == Math.abs(num)) {
                System.out.println("Hello World!");
                //System.out.println("jinru");
            }
            System.out.println(Math.abs(-5.8));
            System.out.println(Math.abs(4.8));
        }

        public static void  ok(){
        System.out.println("我是父类的静态方法");
    }
    public void ok1(){
        System.out.println("我是父类的普通方法");
    }

}
