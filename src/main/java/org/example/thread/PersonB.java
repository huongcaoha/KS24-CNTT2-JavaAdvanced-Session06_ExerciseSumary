package org.example.thread;

import org.example.runable.TickerCounter;

public class PersonB extends Thread{
    public PersonB(String name) {
        super(name);
    }

    @Override
    public void run() {
        while (TickerCounter.totalTicket > 0 ){
            System.out.println("Person B đã mua đc vé ");
            TickerCounter.sellTicket();
//            try {
//                Thread.sleep(1000);
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
        }
    }
}
