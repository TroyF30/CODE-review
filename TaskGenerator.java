import java.util.Random;

public class TaskGenerator implements TaskGeneratorInterface {

    private int currentEnergyStorage;
    private Random random;
    private double taskGenerationProbability;

    public TaskGenerator() {
        currentEnergyStorage = DEFAULT_ENERGY;
        random = new Random();
    }

    public TaskGenerator(double taskGenerationProbability) {
        this.taskGenerationProbability = taskGenerationProbability;
        random = new Random();
        currentEnergyStorage = DEFAULT_ENERGY;
    }

    // Constructor with seed
    public TaskGenerator(double taskGenerationProbability, long seed) {
        this.taskGenerationProbability = taskGenerationProbability;
        random = new Random(seed);
        currentEnergyStorage = DEFAULT_ENERGY;
    }

    @Override
    public void decrementEnergyStorage(TaskInterface.TaskType arg0) {
        if (arg0.equals(TaskInterface.TaskType.FISHING) || (arg0.equals(TaskInterface.TaskType.MINING))) {
            currentEnergyStorage -= 20;
        } else if (arg0.equals(TaskInterface.TaskType.FEEDING)
                || (arg0.equals(TaskInterface.TaskType.FARM_MAINTENANCE))) {
            currentEnergyStorage -= 10;
        } else if (arg0.equals(TaskInterface.TaskType.FORAGING) || (arg0.equals(TaskInterface.TaskType.SOCIALIZING))) {
            currentEnergyStorage -= 0;
        }
    }

    @Override
    public Task getNewTask(int hourCreated, TaskInterface.TaskType taskType, String taskDescription) {
        return new Task(0, taskType, hourCreated, taskDescription);
    }

    @Override
    public void resetCurrentEnergyStorage() {
        currentEnergyStorage = DEFAULT_ENERGY;
    }

    @Override
    public int getCurrentEnergyStorage() {
        return currentEnergyStorage;
    }

    @Override
    public void setCurrentEnergyStorage(int newEnergyNum) {
        currentEnergyStorage = newEnergyNum;
    }

    @Override
    public boolean generateTask() {
        double probab = random.nextDouble(1);
        if (probab <= taskGenerationProbability) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public int getUnlucky(Task task, double unluckyProbability) {
        TaskInterface.TaskType type = task.getTaskType();
        double passoutProbab = type.getPassingOutProbability();
        double deathProbab = type.getDyingProbability();

 
        if (type == TaskInterface.TaskType.MINING && unluckyProbability <= deathProbab) {
  
            currentEnergyStorage = (int) (currentEnergyStorage * 0.25);
            task.setPriority(0);
            return 2; // DEATH
        }


        if (unluckyProbability <= passoutProbab) {
            currentEnergyStorage /= 2;
            return 1; // PASSED OUT
        }

        return 0; // SURVIVED
    }

    

    @Override
    public String toString(Task task, Task.TaskType taskType) {
        if (taskType == Task.TaskType.MINING) {
            return "     Mining " + task.getTaskDescription() + " at " + currentEnergyStorage
                    + " energy points (Priority:" + task.getPriority() + ")";
        }
        if (taskType == Task.TaskType.FISHING) {
            return "     Fishing " + task.getTaskDescription() + " at " + currentEnergyStorage
                    + " energy points (Priority:" + task.getPriority() + ")";
        }
        if (taskType == Task.TaskType.FARM_MAINTENANCE) {
            return "     Farm Maintenance " + task.getTaskDescription() + " at " + currentEnergyStorage
                    + " energy points (Priority:" + task.getPriority() + ")";
        }
        if (taskType == Task.TaskType.FORAGING) {
            return "     Foraging " + task.getTaskDescription() + " at " + currentEnergyStorage
                    + " energy points (Priority:" + task.getPriority() + ")";
        }
        if (taskType == Task.TaskType.FEEDING) {
            return "     Feeding " + task.getTaskDescription() + " at " + currentEnergyStorage
                    + " energy points (Priority:" + task.getPriority() + ")";
        }
        if (taskType == Task.TaskType.SOCIALIZING) {
            return "     Socializing " + task.getTaskDescription() + " at " + currentEnergyStorage
                    + " energy points (Priority:" + task.getPriority() + ")";
        } else {
            return "nothing to see here...";
        }
    }

}