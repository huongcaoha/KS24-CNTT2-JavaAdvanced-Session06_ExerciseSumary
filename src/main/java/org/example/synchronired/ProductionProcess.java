package org.example.synchronired;

public class ProductionProcess {
    private static int quantity = 0;
    private static final int MAXQUANTITY = 10 ;
    public synchronized void production() throws InterruptedException {
        while (true){
            if(quantity == MAXQUANTITY){
                System.out.println("Kho đã đầy , nghỉ cái đã");
                wait();

            }
            System.out.println("Đã sản xuất đc thêm 1 sản phẩm . Hiện có : " + quantity + " sản phẩm");
            quantity++;
            notify();
            Thread.sleep(1000);
        }
    }

    public synchronized void consume() throws InterruptedException {
        while (true){
            if(quantity == 0){
                System.out.println("Kho hết hàng , nghĩ cái đã");
                wait();
            }
            System.out.println("Đã bán đc thêm 1 sản phẩm . Hiện có : "+ quantity + " sản phẩm");
            quantity--;
            notify();
            Thread.sleep(1000);

        }
    }
}
