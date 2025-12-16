package com.mtcoding.ex03;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class MyServer {
    public static void main(String[] args) throws IOException {
        //1. 리스너
        ServerSocket ss = new ServerSocket(20000); // 포트 번호 지정

        //2. 소켓
        System.out.println("[server] waiting..");
        Socket socket = ss.accept();
        System.out.println("[server] connected");

        //3. 버퍼(사용자의 요청 받아야 하므로 리드버퍼)
        InputStream in = socket.getInputStream();
        InputStreamReader ir = new InputStreamReader(in);
        BufferedReader br = new BufferedReader(ir);

        String msg = br.readLine();
        System.out.println("[server accept msg]: "+msg);
    }
}
