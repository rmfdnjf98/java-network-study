package com.mtcoding.ex05;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class MyClient3 {
    public static void main(String[] args) {
        try{
            Socket socket = new Socket("127.0.0.1",20000); //시스템 콜, 원하는 IP, 소켓연결

            Scanner sc = new Scanner(System.in);
            PrintWriter pw =new PrintWriter(socket.getOutputStream(),true); // true 시 자동 flush
            //읽기버퍼
            Scanner socketSc = new Scanner(socket.getInputStream());

            while (true){
                String keyboardData = sc.nextLine(); //컴퓨터가 키보드로부터 받아 읽는 데이터
                pw.println(keyboardData); // ln이 \n을 대체하여 autoflush가 된다.
                String recv = socketSc.nextLine();
                System.out.println("서버로 부터 받은 메세지 : "+recv);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
