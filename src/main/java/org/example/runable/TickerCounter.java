package org.example.runable;

public class TickerCounter {
    public static int totalTicket = 10 ;

    public synchronized static void sellTicket(){
        if (totalTicket > 0) {
            totalTicket--;
        }

    }
}
