package com.mtcoding.ex06;

import com.google.gson.Gson;

import java.io.PrintWriter;
import java.net.Socket;
import java.util.Arrays;
import java.util.Scanner;

public class MyClient4 {
    public static void main(String[] args) {
        try{
            Socket socket = new Socket("127.0.0.1",20000); //시스템 콜, 원하는 IP, 소켓연결

            //쓰기
            PrintWriter pw =new PrintWriter(socket.getOutputStream(),true); // true 시 자동 flush
            //읽기버퍼
            Scanner socketSc = new Scanner(socket.getInputStream());

            Person person = new Person(1, "홍길동", 15, Arrays.asList("축구", "농구"));
            Gson gson = new Gson(); // {"no":1,"name":"홍길동","age":20,"hobby":["축구","농구"]}
            String json = gson.toJson(person);

            pw.println(json); // ln이 \n을 대체하여 autoflush가 된다.// 네트워크를 타고 서버로 이동

            String recv = socketSc.nextLine();
            System.out.println("서버로 부터 받은 메세지 : " + recv);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
