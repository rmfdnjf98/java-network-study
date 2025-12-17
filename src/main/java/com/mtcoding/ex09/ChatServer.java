package com.mtcoding.ex09;

import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Vector;
import java.util.concurrent.CopyOnWriteArrayList;

class ClientThread implements Runnable{
    Socket socket;
    PrintWriter sender;
    Scanner receiver;

    public ClientThread(Socket socket, PrintWriter sender, Scanner receiver) {
        this.socket = socket;
        this.sender = sender;
        this.receiver = receiver;
    }

    @Override
    public void run() {
        while(true){
            System.out.println("[server] 새로운 메세지 수신 대기중~~~~~~~~~~~~~");
            String msg = receiver.nextLine();

            for (ClientThread t : ChatServer.boxes){
                t.sender.println(msg);
                System.out.println("[server] 새로운 메시지 전체 브로드캐스팅----------------");
            }
        }
    }
}

public class ChatServer {

    static List<ClientThread> boxes = new CopyOnWriteArrayList<>();


    public static void main(String[] args) {
        try {
            ServerSocket ss = new ServerSocket(10000);
            while(true){
                Socket socket = ss.accept();
                System.out.println();
                PrintWriter sender = new PrintWriter(socket.getOutputStream(),true);
                Scanner receiver = new Scanner(socket.getInputStream());
                ClientThread t1 = new ClientThread(socket,sender,receiver);
                boxes.add(t1);
                new Thread(t1).start();
                System.out.println("[server] 클라이언트 socket, Buffer2개, Thread 생성되서 Box에 담겨유~~~~~~~~");
            }


        } catch (Exception e) {
            System.out.println("서버 오류 : "+e.getMessage());
        }
    }
}