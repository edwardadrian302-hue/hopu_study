package com.hp.test;

import java.util.concurrent.Callable;

public class CallableTest implements Callable {
    @Override
    public Object call() throws Exception {
        System.out.println("实现接口Callable:"+Thread.currentThread().getName());
        return "chenggong";
    }
}
