package academy.devdojo.maratonajava.javacore.ZZGconcorrencia.test;

import java.util.concurrent.*;

class RandomNumberCalleble implements Callable<String> {

    @Override
    public String call() throws Exception {
        int count = ThreadLocalRandom.current().nextInt(1, 10);

        for (int i = 0; i < count; i++) {
            System.out.printf("%s executando uma tarefa callable...%n", Thread.currentThread().getName());
        }
        return String.format("%s finished and the random number is %d", Thread.currentThread().getName(), count);
    }
}
public class CallableTets01 {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        RandomNumberCalleble randomNumberCalleble = new RandomNumberCalleble();
        ExecutorService executorService = Executors.newFixedThreadPool(2);
        Future<String> future = executorService.submit(randomNumberCalleble);
        String s = future.get();
        System.out.printf("Program finished %s", s);
        executorService.shutdown();
    }
}
