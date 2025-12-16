package com.mtcoding.ex04;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class MyServer2 {
    public static void main(String[] args) {
        try {
            ServerSocket ss = new ServerSocket(20000); // 이 서버소켓에 포트로 연결
            Socket socket = ss.accept(); // (포트 연결 시)리스너가 accept(); 호출 -> 소켓 생성

            InputStream in = socket.getInputStream(); // 클라이언트랑 소켓이랑 연결
            InputStreamReader ir = new InputStreamReader(in);
            BufferedReader br = new BufferedReader(ir);

            while(true){
                String line = br.readLine();  // enter키 까지 읽기(상대가 \n 해줘야 인식)
                System.out.println("[server] "+line);
            }

        } catch (Exception e) {
            e.printStackTrace(); // 예외 생길 시 보고서처럼 출력해준다.
        }
    }
}
