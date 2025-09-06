class OddNumberThread extends Thread {
    @Override
    public void run() {
        System.out.println("Bắt đầu thread OddNumberThread...");
        for (int i = 200; i <= 600; i++) {
            if (i % 2 == 1) {
                System.out.println("Số lẻ: " + i);
            }
            try {
                Thread.sleep(5);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Kết thúc thread OddNumberThread.");
    }
}

class AvgEvenNumbers implements Runnable {
    @Override
    public void run() {
        System.out.println("Bắt đầu thread AvgEvenNumbers...");
        long sum = 0;
        int count = 0;
        for (int i = 100; i <= 160; i++) {
            if (i % 2 == 0) {
                sum += i;
                count++;
            }
            try {
                Thread.sleep(5);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Trung bình cộng các số chẵn trong khoảng 100-160 là: " + (double)sum/count);
        System.out.println("Kết thúc thread AvgEvenNumbers.");
    }
}

public class ThreadExample2 {
    public static void main(String[] args) {
        OddNumberThread oddThread = new OddNumberThread();
        oddThread.start();

        Thread avgThread = new Thread(new AvgEvenNumbers());
        avgThread.start();
    }
}

