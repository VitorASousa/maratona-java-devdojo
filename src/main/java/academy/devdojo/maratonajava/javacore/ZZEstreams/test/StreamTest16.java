package academy.devdojo.maratonajava.javacore.ZZEstreams.test;

import java.util.stream.LongStream;
import java.util.stream.Stream;

public class StreamTest16 {

    public static void main(String[] args) {
        System.out.println(Runtime.getRuntime().availableProcessors());
        long num = 10_000_000;
        sunFor(num);
        sunStream(num);
        sunParallelStream(num);
        sunLongStream(num);
        sunParallelLongStream(num);
    }

    private static void sunFor(long num) {
        System.out.println("Sun for");
        long result = 0;
        long init = System.currentTimeMillis();
        for (long i = 1; i<= num; i++){
            result+=1;
        }
        long end = System.currentTimeMillis();
        System.out.println(result + " " + (end-init) + " ms");
    }

    private static void sunStream(long num) {
        System.out.println("sunStream");
        long init = System.currentTimeMillis();
        long result = Stream.iterate(1L, i -> i + 1).limit(num).reduce(0L, Long::sum);
        long end = System.currentTimeMillis();
        System.out.println(result + " " + (end-init) + " ms");
    }

    private static void sunParallelStream(long num) {
        System.out.println("sunParallelStream");
        long init = System.currentTimeMillis();
        long result = Stream.iterate(1L, i -> i + 1).limit(num).parallel().reduce(0L, Long::sum);
        long end = System.currentTimeMillis();
        System.out.println(result + " " + (end-init) + " ms");
    }

    private static void sunLongStream(long num) {
        System.out.println("sunLongStream");
        long init = System.currentTimeMillis();
        long result = LongStream.rangeClosed(1L, num).reduce(0L, Long::sum);
        long end = System.currentTimeMillis();
        System.out.println(result + " " + (end-init) + " ms");
    }

    private static void sunParallelLongStream(long num) {
        System.out.println("sunParallelLongStream");
        long init = System.currentTimeMillis();
        long result = LongStream.rangeClosed(1L, num).parallel().reduce(0L, Long::sum);
        long end = System.currentTimeMillis();
        System.out.println(result + " " + (end-init) + " ms");
    }
}
