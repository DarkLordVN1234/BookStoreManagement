class EvenNumberThread extends Thread {
    @Override
    public void run() {
        System.out.println("Bắt đầu thread EvenNumberThread...");
        int count = 0;
        int number = 0;
        while (count < 20) {
            if (number % 2 == 0) {
                System.out.println("Số chẵn: " + number);
                count++;
            }
            number++;
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Kết thúc thread EvenNumberThread.");
    }
}
class SumOfMultiplesOfThree implements Runnable {
    @Override
    public void run() {
        System.out.println("Bắt đầu thread SumOfMultiplesOfThree...");
        long sum = 0;
        for (int i = 200; i <= 800; i++) {
            if (i % 3 == 0) {
                sum += i;
            }
            try {
                System.out.println(sum);
                Thread.sleep(50);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Tổng các số chia hết cho 3 trong khoảng 200-800 là: " + sum);
        System.out.println("Kết thúc thread SumOfMultiplesOfThree.");
    }
}
public class ThreadExample {
    public static void main(String[] args) {
        EvenNumberThread evenThread = new EvenNumberThread();
        evenThread.start();

        SumOfMultiplesOfThree SumThread = new SumOfMultiplesOfThree();
        Thread sumThread = new Thread(SumThread);
        sumThread.start();
    }
}