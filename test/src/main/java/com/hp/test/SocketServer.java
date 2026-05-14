package com.hp.test;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class SocketServer {
    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket=new ServerSocket(8086);
        Socket accept = serverSocket.accept();
        System.out.println(accept);

    }
    
}
