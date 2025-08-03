package academy.devdojo.maratonajava.javacore.ZZGconcorrencia.test;

import academy.devdojo.maratonajava.javacore.ZZGconcorrencia.service.StoreService;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

public class CompletableFutureTest01 {
    public static void main(String[] args) {
        StoreService storeService = new StoreService();
        //searchPricesSync(storeService);
        //searchPricesAsync(storeService);
        searchPricesCompletableAsync(storeService);

    }

    private static void searchPricesSync(StoreService storeService) {
        long start = System.currentTimeMillis();
        System.out.println(storeService.getPriceSync("store 1"));
        System.out.println(storeService.getPriceSync("store 2"));
        System.out.println(storeService.getPriceSync("store 3"));
        System.out.println(storeService.getPriceSync("store 4"));
        System.out.println(storeService.getPriceSync("store 5"));
        System.out.println(storeService.getPriceSync("store 6"));
        System.out.println(storeService.getPriceSync("store 7"));
        long end = System.currentTimeMillis();
        System.out.printf("Time passed to searchPricesSync %dms%n", (end - start));

    }

    private static void searchPricesAsync(StoreService storeService) {
        long start = System.currentTimeMillis();

        Future<Double> pricesAsyncFuture1 = storeService.getPricesAsyncFuture("store 1");
        Future<Double> pricesAsyncFuture2 = storeService.getPricesAsyncFuture("store 2");
        Future<Double> pricesAsyncFuture3 = storeService.getPricesAsyncFuture("store 3");
        Future<Double> pricesAsyncFuture4 = storeService.getPricesAsyncFuture("store 4");

        try {
            System.out.println(pricesAsyncFuture1.get());
            System.out.println(pricesAsyncFuture2.get());
            System.out.println(pricesAsyncFuture3.get());
            System.out.println(pricesAsyncFuture4.get());
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }

        long end = System.currentTimeMillis();
        System.out.printf("Time passed to searchPricesSync %dms%n", (end - start));
        storeService.shutdown();
    }

    private static void searchPricesCompletableAsync(StoreService storeService) {
        long start = System.currentTimeMillis();

        CompletableFuture<Double> pricesAsyncFuture1 = storeService.getPricesAsyncCompletableFuture("store 1");
        CompletableFuture<Double> pricesAsyncFuture2 = storeService.getPricesAsyncCompletableFuture("store 2");
        CompletableFuture<Double> pricesAsyncFuture3 = storeService.getPricesAsyncCompletableFuture("store 3");
        CompletableFuture<Double> pricesAsyncFuture4 = storeService.getPricesAsyncCompletableFuture("store 4");

        System.out.println(pricesAsyncFuture1.join());
        System.out.println(pricesAsyncFuture2.join());
        System.out.println(pricesAsyncFuture3.join());
        System.out.println(pricesAsyncFuture4.join());

        long end = System.currentTimeMillis();
        System.out.printf("Time passed to searchPricesSync %dms%n", (end - start));
    }
}
