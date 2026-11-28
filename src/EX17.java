import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class EX17 {
    public static void main(String[] args) throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(2);

        executor.submit(() -> {
            System.out.println("Tarefa 1 iniciada por " + Thread.currentThread().getName());
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println("Tarefa 1 concluída!");
        });

        executor.submit(() -> {
            System.out.println("Tarefa 2 iniciada por " + Thread.currentThread().getName());
            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println("Tarefa 2 concluída!");
        });

        executor.shutdown();
        boolean finalizou = executor.awaitTermination(5, TimeUnit.SECONDS);

        System.out.println("Todas as tarefas finalizaram no prazo? " + finalizou);
    }
}