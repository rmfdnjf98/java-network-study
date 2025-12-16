package com.mtcoding.ex05;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class MyServer3 {
    public static void main(String[] args) {
        try {
            ServerSocket ss = new ServerSocket(20000); // 이 서버소켓에 포트로 연결
            Socket socket = ss.accept(); // (포트 연결 시)리스너가 accept(); 호출 -> 소켓 생성

            //읽기버퍼
            Scanner sc = new Scanner(socket.getInputStream());

            //쓰기버퍼
            PrintWriter pw =new PrintWriter(socket.getOutputStream(),true);

            while(true){
                String line = sc.nextLine();  // enter키 까지 읽기(상대가 \n 해줘야 인식)
                System.out.println("[server] "+line);
                pw.println("ok"); //autoFlush
            }

        } catch (Exception e) {
            e.printStackTrace(); // 예외 생길 시 보고서처럼 출력해준다.
        }
    }
}
