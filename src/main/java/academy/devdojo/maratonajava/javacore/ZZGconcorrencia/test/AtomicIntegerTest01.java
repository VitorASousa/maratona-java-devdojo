package academy.devdojo.maratonajava.javacore.ZZGconcorrencia.test;


import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class Couter {
    private int caout;
    private final AtomicInteger atomicInteger = new AtomicInteger();
    private Lock lock = new ReentrantLock();

    void increment() {
        lock.lock();
        try {
            caout++;
            atomicInteger.incrementAndGet();
        } finally {
            lock.unlock();
        }
    }

    public int getCaout() {
        return caout;
    }

    public AtomicInteger getAtomicInteger() {
        return atomicInteger;
    }
}

public class AtomicIntegerTest01 {
    public static void main(String[] args) throws InterruptedException {
        Couter couter = new Couter();
        Runnable r = () -> {
            for (int i = 0; i < 10000; i++) {
                couter.increment();
            }
        };

        Thread thread1 = new Thread(r);
        Thread thread2 = new Thread(r);
        thread1.start();
        thread2.start();
        thread1.join();
        thread2.join();
        System.out.println(couter.getCaout());
        System.out.println(couter.getAtomicInteger());
    }
}
