/** Секундомер на основе System.currentTimeMillis(). */
public class StopWatch {
    private long startTime;
    private long endTime;

    public StopWatch() {
        startTime = System.currentTimeMillis();
        endTime = startTime;
    }

    public long getStartTime() {
        return startTime;
    }

    public long getEndTime() {
        return endTime;
    }

    public void start() {
        startTime = System.currentTimeMillis();
    }

    public void stop() {
        endTime = System.currentTimeMillis();
    }

    /** Возвращает прошедшее время в миллисекундах. */
    public long getElapsedTime() {
        return endTime - startTime;
    }
}
