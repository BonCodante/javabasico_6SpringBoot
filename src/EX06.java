public class EX06 {
    public static void main(String[] args) {
        Runnable tarefa = () -> {
            String nomeThread = Thread.currentThread().getName();
            for (int i = 1; i <= 3; i++) {
                System.out.println(nomeThread + " -> execução " + i);
            }
        };

        Thread t1 = new Thread(tarefa, "Worker-1");
        Thread t2 = new Thread(tarefa, "Worker-2");

        t1.start();
        t2.start();
    }
}