package org.example.thread;

public class SubRunable implements Runnable {
    @Override
    public void run() {
        for (int i = 3; i<100;i += 3){}
    }
}
