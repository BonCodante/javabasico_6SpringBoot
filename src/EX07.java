import java.util.concurrent.atomic.AtomicInteger;

public class EX07 {
    public static void main(String[] args) throws InterruptedException {
        AtomicInteger contador = new AtomicInteger(0);

        Runnable incrementar50 = () -> {
            for (int i = 0; i < 50; i++) {
                contador.incrementAndGet();
            }
        };

        Thread t1 = new Thread(incrementar50);
        Thread t2 = new Thread(incrementar50);

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("Valor final do contador atômico: " + contador.get());
    }
}