package org.example.thread;

import org.example.runable.TickerCounter;

public class PersonA extends Thread{
    public PersonA(String name) {
        super(name);
    }

    @Override
    public void run() {
        while (TickerCounter.totalTicket > 0){
            System.out.println("Person A đã mua đc vé");
            TickerCounter.sellTicket();
//            try {
//                Thread.sleep(1000);
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
        }
    }
}
