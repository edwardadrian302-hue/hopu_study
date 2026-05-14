package com.hp.shiro;

import org.apache.shiro.crypto.hash.SimpleHash;
import org.apache.shiro.util.ByteSource;

public class SimpleHashTest {
    public static void main(String[] args) {
        String password="123456";
//        SimpleHash simpleHash = new SimpleHash("md5", password);
//        System.out.println("加密后："+simpleHash.toString());
//        //a 为盐   SimpleHash("方法名",密码,盐，加密次数)
//        SimpleHash simpleHash1 = new SimpleHash("md5", password, ByteSource.Util.bytes("a"));
//        System.out.println("加盐加密："+simpleHash1);
//
//        SimpleHash simpleHash2 = new SimpleHash("md5", password, ByteSource.Util.bytes("a"));
//        System.out.println("加盐加密："+simpleHash2);
//
//        SimpleHash simpleHash3 = new SimpleHash("md5", password, ByteSource.Util.bytes("a"),2);
//        System.out.println("加盐加密："+simpleHash3);
        SimpleHash simpleHash3 = new SimpleHash("md5", password, ByteSource.Util.bytes("czbz"),2);
        System.out.println("加盐加密："+simpleHash3);
    }
}
