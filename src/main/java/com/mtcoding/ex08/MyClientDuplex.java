package com.mtcoding.ex08;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class MyClientDuplex {

    public static void main(String[] args) {
        try {
            Socket socket =new Socket("192.168.0.",20000);

            //키보드 연결
            Scanner keyboardSc = new Scanner(System.in);
            //읽기버퍼
            Scanner socketSc  = new Scanner(socket.getInputStream());
            //쓰기 번퍼
            PrintWriter pw = new PrintWriter(socket.getOutputStream(),true);

            // 수신 스레드 서버에서 클라이언트
            Thread receiver = new Thread(() -> {
                try{
                    while(socketSc.hasNextLine()){
                        String recv = socketSc.nextLine();
                        System.out.println("[client][recv] "+ recv);
                    }
                } catch (Exception e) {
                    System.out.println("[client] receiver 종료: "+e.getMessage());
                }
            });

            // 2) 송신 스레드: 클라이언트 -> 서버 (키보드)
            Thread sender = new Thread(() -> {
                try {
                    while(true){
                        String msg = keyboardSc.nextLine();
                        pw.println(msg);

                        if ("quit".equalsIgnoreCase(msg)){
                            try {socket.close();} catch (Exception ignore) {}
                            break;
                        };
                    }
                } catch (Exception e) {
                    System.out.println("[client] sender 종료: " + e.getMessage());
                }
            });

            receiver.start();
            sender.start();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}