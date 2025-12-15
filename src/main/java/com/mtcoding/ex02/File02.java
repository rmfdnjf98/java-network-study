package com.mtcoding.ex02;

import java.io.*;

//파일 읽기
public class File02 {
    public static void main(String[] args) {
        try {
            FileReader fr = new FileReader("socket.txt"); // 파일에 연결된 바이트 스트림
            BufferedReader br = new BufferedReader(fr); // 버퍼 상자
            String line = br.readLine();
            System.out.println(line);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
