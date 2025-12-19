class SharedCounter {
    private int counter = 0;

    public synchronized void increment(String threadName) {
        counter++;
        System.out.println(threadName + " incremented counter to: " + counter);
    }
}

class NumberThread extends Thread {
    private SharedCounter sharedCounter;

    public NumberThread(SharedCounter sharedCounter) {
        this.sharedCounter = sharedCounter;
    }

    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("NumberThread: " + i);
            sharedCounter.increment("NumberThread");
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

class SquareThread implements Runnable {
    private SharedCounter sharedCounter;

    public SquareThread(SharedCounter sharedCounter) {
        this.sharedCounter = sharedCounter;
    }

    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("SquareThread: " + (i * i));
            sharedCounter.increment("SquareThread");
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class MultithreadingDemo {
    public static void main(String[] args) {
        SharedCounter sharedCounter = new SharedCounter();

        NumberThread t1 = new NumberThread(sharedCounter);
        Thread t2 = new Thread(new SquareThread(sharedCounter));

        t1.start();
        t2.start();
    }
}