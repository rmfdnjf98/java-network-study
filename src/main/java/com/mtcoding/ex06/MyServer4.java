package com.mtcoding.ex06;

import com.google.gson.Gson;

import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class MyServer4 {
    public static void main(String[] args) {
        try {
            ServerSocket ss = new ServerSocket(20000); // 이 서버소켓에 포트로 연결
            Socket socket = ss.accept(); // (포트 연결 시)리스너가 accept(); 호출 -> 소켓 생성

            //읽기버퍼
            Scanner sc = new Scanner(socket.getInputStream());
            //쓰기버퍼
            PrintWriter pw =new PrintWriter(socket.getOutputStream(),true);

            while(true){
                String line = sc.nextLine();  // enter키 까지 읽기(상대가 \n 해줘야 인식) // 클라이언트가 보낸 JSON 한 줄을 받음
                Gson gson = new Gson();
                Person p = gson.fromJson(line,Person.class); //json으로 들어온 라인을 Person.class 바꿔줘

                System.out.println(p.getNo());
                System.out.println(p.getName());
                System.out.println(p.getAge());
                System.out.println(p.getHobby().get(0));
                System.out.println(p.getHobby().get(1));

                if (p.getAge() <= 20) {
                    pw.println("미성년자입니다.");
                }else{
                    pw.println("성인입니다.");
                }

                pw.println("ok"); //autoFlush

            }

        } catch (Exception e) {
            e.printStackTrace(); // 예외 생길 시 보고서처럼 출력해준다.
        }
    }
}
