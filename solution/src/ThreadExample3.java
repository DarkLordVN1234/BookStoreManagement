import java.io.FileWriter;
import java.io.IOException;
import java.math.BigInteger;

class DoLa implements Runnable {
    @Override
    public void run() {
        System.out.println("Bắt đầu thực thi: " + Thread.currentThread().getName());
        for (int i = 1; i <= 100; i++) {
            BigInteger factorial = BigInteger.ONE;
            for (int j = 1; j <= i; j++) {
                factorial = factorial.multiply(BigInteger.valueOf(j));
            }
            System.out.println("Giai thua cua " + i + " la:" + factorial);
        }
        System.out.println("Kết thúc thực thi: " + Thread.currentThread().getName());
    }
}

class Euro implements Runnable {
    @Override
    public void run() {
        System.out.println("Bắt đầu thread Euro...");
        long sum = 0;
        int count = 0;
        for (int i = 1; i <= 50; i++) {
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
        System.out.println("Trung bình cộng các số chẵn trong khoảng 1-50 là: " + (double)sum/count);
        System.out.println("Kết thúc thread Euro.");
    }
}

class Calculator implements Runnable {
    @Override
    public void run() {
        System.out.println("Bắt đầu thread Calculator...");
        long sum = 0;
        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 1) {
                sum += i;
            }
            try {
                Thread.sleep(5);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Tích của các số trong khoảng 1-100 là: " + sum);
        try (FileWriter writer = new FileWriter("total_odd_numbers.txt")){
            writer.write("Tong cua cac so le tu 1 den 100 la: " + sum);
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
        System.out.println("Kết thúc thread Calculator.");
    }
}

public class ThreadExample3 {
    public static void main(String[] args) {
        Thread dolaThread = new Thread(new DoLa());
        Thread euroThread = new Thread(new Euro());
        Thread calculatorThread = new Thread(new Calculator());

        dolaThread.setName("DoLa");
        euroThread.setName("Euro");
        calculatorThread.setName("Calculator");

        // In tên của 3 thread
        System.out.println("Tên của Thread thứ nhất: " + dolaThread.getName());
        System.out.println("Tên của Thread thứ hai: " + euroThread.getName());
        System.out.println("Tên của Thread thứ ba: " + calculatorThread.getName());

        // Bắt đầu thực thi 3 thread
        System.out.println("\nBắt đầu thực thi 3 thread...");
        dolaThread.start();
        euroThread.start();
        calculatorThread.start();
    }
}
