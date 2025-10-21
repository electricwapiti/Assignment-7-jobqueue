
public class JobQueue {
    private PriorityQueue<Job> queue;

    public JobQueue() {
        queue = new PriorityQueue<>();
    }

    public void insert(Job job) {
        queue.enqueue(job);
    }

    public void runHighestPriority() {
        Job job = queue.dequeue();
        if (job != null) {
            job.execute();
        }
    }
}
