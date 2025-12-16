package com.mtcoding.ex04;

import java.io.*;
import java.net.Socket;

public class MyClient2 {
    public static void main(String[] args) {
        try{
            Socket socket = new Socket("192.168.0.17",20000); //시스템 콜, 원하는 IP, 소켓연결

            InputStream keyStream = System.in;
            InputStreamReader keyReader = new InputStreamReader(keyStream);
            BufferedReader keyBuf = new BufferedReader(keyReader);
            OutputStream out = socket.getOutputStream();
            OutputStreamWriter ow = new OutputStreamWriter(out);
            BufferedWriter bw = new BufferedWriter(ow);

            while (true){
                String keyboardData = keyBuf.readLine(); //컴퓨터가 키보드로부터 받아 읽는 데이터
                bw.write(keyboardData); // 키보드로 받은 데이터 쓰는
                bw.write("\n"); // readline()은 \n 필요하다.
                bw.flush();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
