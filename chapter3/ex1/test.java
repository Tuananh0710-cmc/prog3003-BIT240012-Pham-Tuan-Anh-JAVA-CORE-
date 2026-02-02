/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.btchuong3;

/**
 *
 * @author panhh
 */
public class test {public class Main {
    public static void main(String[] args) {

        // Khởi chạy WorkerThread
        WorkerThread workerThread = new WorkerThread();
        workerThread.start();

        // Khởi chạy WorkerRunnable
        WorkerRunnable workerRunnable = new WorkerRunnable();
        Thread thread = new Thread(workerRunnable);
        thread.start();
    }
}

    
}
