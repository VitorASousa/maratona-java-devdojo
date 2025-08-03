package academy.devdojo.maratonajava.javacore.ZZFthreads.test;

import academy.devdojo.maratonajava.javacore.ZZFthreads.domain.Account;

public class ThreadAccountTest01 implements Runnable {
    private final Account account = new Account();

    public static void main(String[] args) throws InterruptedException {
        ThreadAccountTest01 ThreadAccountTest = new ThreadAccountTest01();
        Thread t1 = new Thread(ThreadAccountTest, "Vitor");
        Thread t2 = new Thread(ThreadAccountTest, "Maria");

        t1.start();
        t2.start();

    }

    private void withdrawal(int amount) {
        System.out.println(getThreadName() + " Fora do synchronized -----");
        synchronized (account) {
            System.out.println(getThreadName() + " Dentro do synchronized *****");
            if (account.getBalance() >= amount) {
                System.out.println(getThreadName() + " Está indo sacar dinheiro");
                account.withdrawal(amount);
                System.out.println(getThreadName() + " Completou o saque, Valor atual da conta " + account.getBalance());
            } else {
                System.out.println("Sem dinheiro para " + getThreadName() + " efetuar o saque " + account.getBalance());
            }
        }
    }

    private static String getThreadName() {
        return Thread.currentThread().getName();
    }

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            withdrawal(10);
            if (account.getBalance() == 0) {
                System.out.println("FODEU");
            }
        }
    }
}
