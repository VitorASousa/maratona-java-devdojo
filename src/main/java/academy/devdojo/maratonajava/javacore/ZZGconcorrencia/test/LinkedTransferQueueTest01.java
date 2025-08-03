package academy.devdojo.maratonajava.javacore.ZZGconcorrencia.test;

import java.util.concurrent.LinkedTransferQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TransferQueue;

public class LinkedTransferQueueTest01 {
    public static void main(String[] args) throws InterruptedException {
        // LinkedTransferQueue É uma junção dessas classes em um unico lugar ➡➡> ConcurrentLinkedQueue, SynchronousQueue, LinkedTransferQueue

        TransferQueue<Object> tq = new LinkedTransferQueue<>();
        System.out.println(tq.add("Vitor"));
        System.out.println(tq.offer("Vitor"));
        System.out.println(tq.offer("DevDojo", 10, TimeUnit.SECONDS));
        tq.put("Vitor");
        if (tq.hasWaitingConsumer()){
            tq.transfer("Willian");
        }
        System.out.println(tq.tryTransfer("Academy"));
        System.out.println(tq.tryTransfer("Academy", 5, TimeUnit.SECONDS));
        System.out.println(tq.element());
        System.out.println(tq.peek());
        System.out.println(tq.poll());
        System.out.println(tq.remove());
        System.out.println(tq.take());
        System.out.println(tq.remainingCapacity());
    }
}
