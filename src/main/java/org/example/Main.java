package org.example;

import org.example.runable.TickerCounter;
import org.example.thread.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {
        PersonA personA = new PersonA("PersonA");
        PersonB personB = new PersonB("PersonB");
        personA.start();
        personB.start();
//        CountThread countThread = new CountThread();
//
//
//
//        Thread threadCountEven = new Thread(new RunableCountEven());
//
//
//        Thread thread3 = new Thread(new Runnable() {
//            @Override
//            public void run() {
//                for (int i = 0; i < 10; i++) {
//                    if (i % 2 == 1){
//                        System.out.println(i);
//                    }
//                }
//            }
//        });
//        thread3.start();
//        Thread.yield();
//        threadCountEven.start();
//        threadCountEven.join();
//        countThread.start();

//        Thread threadCountMinute = new Thread(new Runnable() {
//            @Override
//            public void run() {
//                for (int i = 1 ; i <= 60 ; i++){
//                    System.out.println(i);
//                    try {
//                        Thread.sleep(1000);
//                    } catch (InterruptedException e) {
//                        throw new RuntimeException(e);
//                    }
//                }
//            }
//        });
//        threadCountMinute.start();
    }
}