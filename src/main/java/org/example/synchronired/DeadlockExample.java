package org.example.synchronired;

public class DeadlockExample {
    // Hai tài nguyên dùng chung làm "mồi nhử"
    private static final Object resource1 = new Object(); // Tượng trưng cho "Két sắt"
    private static final Object resource2 = new Object(); // Tượng trưng cho "Cái tủ"

    public static void main(String[] args) {

        // Luồng 1: Cố gắng khóa Két rồi mới đến Tủ
        Thread t1 = new Thread(() -> {
            synchronized (resource1) {
                System.out.println("Thread 1: Đã khóa Két sắt. Đang đợi lấy khóa Cái tủ...");

                try { Thread.sleep(100); } catch (InterruptedException e) {}

                synchronized (resource2) {
                    System.out.println("Thread 1: Đã lấy được cả hai!");
                }
            }
        });

        // Luồng 2: Cố gắng khóa Tủ rồi mới đến Két (Tạo ra sự xung đột)
        Thread t2 = new Thread(() -> {
            synchronized (resource2) {
                System.out.println("Thread 2: Đã khóa Cái tủ. Đang đợi lấy khóa Két sắt...");

                try { Thread.sleep(100); } catch (InterruptedException e) {}

                synchronized (resource1) {
                    System.out.println("Thread 2: Đã lấy được cả hai!");
                }
            }
        });

        t1.start();
        t2.start();

        System.out.println("Hệ thống đã bắt đầu chạy. Nếu thấy im lặng quá lâu, nghĩa là đã bị Treo (Deadlock)!");
    }
}
