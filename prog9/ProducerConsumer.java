/*Question9
Write a Java program that demonstrates cooperation between multiple threads using a shared object. Create a class that acts as a buffer and contains synchronized put() and get() methods. One thread places integer values into the buffer, while another thread removes them.
Use the wait() and notify() methods to ensure that:
•	The thread that places values waits when the buffer already contains a value
•	The thread that removes values waits when the buffer is empty
The program should run continuously, displaying the values as they are placed into and removed from the buffer.
*/


class Buffer {
    int value;
    boolean available = false;

    synchronized void put(int value) throws InterruptedException {
        while (available) {
            wait();
        }

        this.value = value;
        System.out.println("Produced: " + value);

        available = true;
        notify();
    }

    synchronized void get() throws InterruptedException {
        while (!available) {
            wait();
        }

        System.out.println("Consumed: " + value);

        available = false;
        notify();
    }
}

class Producer extends Thread {
    Buffer b;

    Producer(Buffer b) {
        this.b = b;
    }

    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                b.put(i);
            }
        }
        catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

class Consumer extends Thread {
    Buffer b;

    Consumer(Buffer b) {
        this.b = b;
    }

    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                b.get();
            }
        }
        catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

public class ProducerConsumer {
    public static void main(String[] args) {

        Buffer b = new Buffer();

        Producer p = new Producer(b);
        Consumer c = new Consumer(b);

        p.start();
        c.start();
    }
}
