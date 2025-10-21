public class Driver {
    public static void main(String[] args) {
        // Create a new JobQueue
        JobQueue queue = new JobQueue();
        
        // Create some test jobs with different priorities
        Job job1 = new Job("Low Priority Task", 1);
        Job job2 = new Job("Medium Priority Task", 5);
        Job job3 = new Job("High Priority Task", 10);
        Job job4 = new Job("Critical Priority Task", 15);
        
        // Insert jobs in random order
        queue.insert(job2);  // Medium
        queue.insert(job4);  // Critical
        queue.insert(job1);  // Low
        queue.insert(job3);  // High
        
        // Run all jobs
        queue.runHighestPriority();  // Should run Critical (15)
        queue.runHighestPriority();  // Should run High (10)
        queue.runHighestPriority();  // Should run Medium (5)
        queue.runHighestPriority();  // Should run Low (1)
    }
}
