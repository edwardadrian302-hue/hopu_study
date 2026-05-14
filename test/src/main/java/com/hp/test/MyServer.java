package com.hp.test;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class MyServer {
    public static void main(String[] args) throws IOException {
        ServerSocket server=new ServerSocket(9999);
        for(;;) {
            Socket incoming = server.accept();
            BufferedReader  reader = new BufferedReader(new InputStreamReader(incoming.getInputStream()));
            PrintWriter out = new PrintWriter(incoming.getOutputStream(), true);
            String str = reader.readLine();
            System.out.println(str);
            out.write("来自服务器端的问候");
        }

    }
}
