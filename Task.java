public class Task implements TaskInterface, Comparable<Task> {

    private int priority;
    private TaskType taskType;
    private String taskDescription;
    private int waittime;
    private int hourCreated;

    // Constructor to initialize the vars
    public Task(int priority, TaskType taskType, int hourCreated, String taskDescription) {
        this.priority = priority;
        this.taskType = taskType;
        this.taskDescription = taskDescription;
        this.waittime = 0;
        this.hourCreated = hourCreated;
    }

    @Override
    public int getPriority() {
        return priority;
    }

    @Override
    public void setPriority(int priority) {
        this.priority = priority;
    }

    @Override
    public TaskInterface.TaskType getTaskType() {
        return taskType;
    }

    @Override
    public String getTaskDescription() {
        return taskDescription;
    }

    @Override
    public void incrementWaitingTime() {
        waittime++;
    }

    @Override
    public void resetWaitingTime() {
        waittime = 0;
    }

    @Override
    public int getWaitingTime() {
        return waittime;
    }

    @Override
    public String toString(){
        return taskType.toString() + " " + taskDescription + " at Hour: " + hourCreated + ":00";
    }

    @Override
    public int compareTo(Task o) {
        int priorityCompare = Integer.compare(this.priority, o.priority);
    
    if (priorityCompare != 0) {
        return priorityCompare;
    }
    

    return Integer.compare(o.hourCreated, this.hourCreated);
    }

}
