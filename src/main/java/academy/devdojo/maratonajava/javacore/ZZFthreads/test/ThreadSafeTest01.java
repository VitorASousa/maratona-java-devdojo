package academy.devdojo.maratonajava.javacore.ZZFthreads.test;

import java.util.ArrayList;
import java.util.List;

class threadSafeNames{
    private final List<String> names = new ArrayList<>();

    public synchronized void add(String name){
        names.add(name);
    }

    public synchronized void removeFirst(){
        if (!names.isEmpty()){
            System.out.println(Thread.currentThread().getName());
            System.out.println(names.remove(0));
        }
    }
}

public class ThreadSafeTest01 {
    public static void main(String[] args) {
        threadSafeNames ThreadSafeNames = new threadSafeNames();
        ThreadSafeNames.add("Vitor");

        Runnable r = ThreadSafeNames::removeFirst;
        new Thread(r, "Thread-01").start();
        new Thread(r, "Thread-02").start();
    }
}
