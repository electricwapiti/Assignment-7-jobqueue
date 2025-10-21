
public class Job implements Comparable<Job> {
    private int priority;
    private String name;

    public Job(int priority, String name) {
        this.priority = priority;
        this.name = name;
    }

    @Override
    public int compareTo(Job other) {
        // Higher priority should come first, so reverse the comparison
        return Integer.compare(other.priority, this.priority);
    }

    void execute() {
        System.out.println("Running the job with name " + this.name + " and priority " + this.priority);
    }

    String getName() {
        return this.name;
    }

    int getPriority() {
        return this.priority;
    }
}