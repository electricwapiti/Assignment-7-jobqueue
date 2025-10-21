

public class App {
  public static void main(String[] args) {
    JobQueue queue = new JobQueue();
    // Create some test jobs
    Job jobA = new Job(5, "This is job a");
    Job jobB = new Job(2, "This is job b");
    Job jobC = new Job(9, "This is job c");
    Job jobD = new Job(8, "This is job d");
    Job jobE = new Job(1, "This is job e");
    
    // Insert jobs
    queue.insert(jobA);
    queue.insert(jobB);
    queue.insert(jobC);
    queue.insert(jobD);
    queue.insert(jobE);
    
    // Run all jobs
    queue.runHighestPriority(); // Calls jobC.execute() since job C has the highest priority
    queue.runHighestPriority(); // Calls jobD.execute()
    queue.runHighestPriority(); // Calls jobA.execute()
    queue.runHighestPriority(); // Calls jobB.execute()
    queue.runHighestPriority(); // Calls jobE.execute()
  }
}
