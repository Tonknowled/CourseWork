package threadpool;

import java.util.concurrent.TimeUnit;

public class Demo {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Запуск демонстрации Thread Pool ===\n");

        // Создаём пул с параметрами:
        // corePoolSize=2, maxPoolSize=4, keepAliveTime=5 сек, queueSize=2, minSpareThreads=1
        CustomThreadPoolExecutor executor = new CustomThreadPoolExecutor(
                2, 4, 5, TimeUnit.SECONDS, 2, 1,
                RejectedPolicy.CALLER_RUNS
        );

        System.out.println("Отправляем 15 задач в пул...\n");

        for (int i = 1; i <= 15; i++) {
            final int taskId = i;
            executor.execute(() -> {
                System.out.println("  [Задача " + taskId + "] Начала выполнение в " +
                        Thread.currentThread().getName());
                try {
                    Thread.sleep(2000); // Имитируем работу
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                System.out.println("  [Задача " + taskId + "] Завершилась");
            });
            Thread.sleep(300); // Небольшая задержка между отправкой задач
        }

        Thread.sleep(8000); // Ждём выполнения
        System.out.println("\n=== Останавливаем пул ===");
        executor.shutdown();

        Thread.sleep(2000);
        System.out.println("\n=== Демонстрация завершена ===");
    }
}