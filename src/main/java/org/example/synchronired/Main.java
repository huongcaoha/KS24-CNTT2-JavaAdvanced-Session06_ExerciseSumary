package org.example.synchronired;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        ProductionProcess productionProcess = new ProductionProcess();
        Thread production = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    productionProcess.production();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        Thread consume = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    productionProcess.consume();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        production.start();
        consume.start();
    }
}
