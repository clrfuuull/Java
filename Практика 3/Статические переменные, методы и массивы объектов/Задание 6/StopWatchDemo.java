public class StopWatchDemo {
    public static void main(String[] args) throws InterruptedException {
        StopWatch watch = new StopWatch();
        watch.start();
        // Небольшая тестовая операция для демонстрации секундомера.
        long sum = 0;
        for (int i = 0; i < 1_000_000; i++) sum += i;
        watch.stop();
        System.out.println("Сумма: " + sum);
        System.out.println("Время выполнения: " + watch.getElapsedTime() + " мс");
        System.out.println("Время начала: " + watch.getStartTime());
        System.out.println("Время окончания: " + watch.getEndTime());
    }
}
