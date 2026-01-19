
import java.util.Scanner;

public class ExceptionHandlingDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter a number: ");
            int num = sc.nextInt();

            System.out.print("Enter divisor: ");
            int divisor = sc.nextInt();

            int result = num / divisor;

            System.out.println("Result = " + result);
        } 
        catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed!");
        }
        catch (Exception e) {
            System.out.println("Error: Invalid input! Please enter only numbers.");
        }
        finally {
            System.out.println("Execution completed.");
        }
    }
}

// --------------------------------------------------

public class BreakContinueDemo {
    public static void main(String[] args) {

        System.out.println("Demonstrating break statement:");
        for (int i = 1; i <= 10; i++) {
            if (i == 6) {
                System.out.println("Break at i = " + i);
                break;
            }
            System.out.println(i);
        }

        System.out.println("\nDemonstrating continue statement:");
        for (int i = 1; i <= 10; i++) {
            if (i == 6) {
                System.out.println("Skipping i = " + i);
                continue;
            }
            System.out.println(i);
        }
    }
}

// --------------------------------------------------

class Buffer {
    private int data;
    private boolean isEmpty = true;

    public synchronized void produce(int value) throws InterruptedException {
        while (!isEmpty) {
            wait();
        }
        data = value;
        System.out.println("Produced: " + value);
        isEmpty = false;
        notify();
    }

    public synchronized int consume() throws InterruptedException {
        while (isEmpty) {
            wait();
        }
        System.out.println("Consumed: " + data);
        isEmpty = true;
        notify();
        return data;
    }
}

class Producer extends Thread {
    Buffer buffer;

    Producer(Buffer buffer) {
        this.buffer = buffer;
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            try {
                buffer.produce(i);
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

class Consumer extends Thread {
    Buffer buffer;

    Consumer(Buffer buffer) {
        this.buffer = buffer;
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            try {
                buffer.consume();
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class ProducerConsumerDemo {
    public static void main(String[] args) {
        Buffer buffer = new Buffer();

        Producer producer = new Producer(buffer);
        Consumer consumer = new Consumer(buffer);

        producer.start();
        consumer.start();
    }
}

// --------------------------------------------------

class FirstThread extends Thread {
    public void run() {
        for(int i = 1; i <= 5; i++) {
            System.out.println("First Thread: " + i);
        }
    }
}

class SecondThread extends Thread {
    public void run() {
        for(int i = 1; i <= 5; i++) {
            System.out.println("Second Thread: " + i);
        }
    }
}

class ThirdThread extends Thread {
    public void run() {
        for(int i = 1; i <= 5; i++) {
            System.out.println("Third Thread: " + i);
        }
    }
}

public class ThreeThreadDemo {
    public static void main(String[] args) {
        FirstThread t1 = new FirstThread();
        SecondThread t2 = new SecondThread();
        ThirdThread t3 = new ThirdThread();

        t1.start();
        t2.start();
        t3.start();
    }
}
