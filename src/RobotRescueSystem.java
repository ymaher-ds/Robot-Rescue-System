public class RobotRescueSystem implements iRobotRescue {

    private Vector robots;
    private PriorityQueue tasks;

    public RobotRescueSystem() {
        this.robots = new Vector(50);
        this.tasks = new PriorityQueue();
    }

    // ########## Part 1 ############
    @Override
    public boolean addRobot(String name, String location, int battery) {
        Robot r = new Robot(name, location, battery);
        this.robots.addLast(r);
        return true;
    }

    @Override
    public boolean addTask(String description, String location, int priority) {
        Task t = new Task(description, location, priority);
        this.tasks.push(t, t.getPriority());
        return true;
    }

    @Override
    public void printAvailableRobots(int minEnergy) {
        for (int i = 0; i < robots.size(); i++) {
            Robot currentRobot = (Robot) robots.get(i); //Casting is important cause Vector returns Object
            if (currentRobot.getBattery() > minEnergy) {
                System.out.println(currentRobot);
            }
        }
    }

    //TODO: Handle this efficiently to reduce instructions and moving operations
    @Override
    public void printPendingTasks() {
        PriorityQueue tmpQueue = new PriorityQueue();
        if (this.tasks.top() == null) {
            System.out.println("NO pending tasks");
        } else {
            while (this.tasks.top() != null) {
                Task currentTask = (Task) this.tasks.pop(); //this line needs fixing
                tmpQueue.push(currentTask, currentTask.getPriority());
                System.out.println(currentTask);
            }
            this.tasks = tmpQueue;
        }
    }

    //TODO: Handle this efficiently for quicker search
    @Override
    public void rechargeRobot(String robotName, int energy) {
        for (int i = 0; i < robots.size(); i++) {
            Robot currentRobot = (Robot) robots.get(i); //Casting is important cause Vector returns Object
            if (robotName != null && robotName.equals(currentRobot.getName())) {
                currentRobot.adjustBattery(energy);
            }
        }
    }

    @Override
    public String toString() {
        return "RobotRescueSystem: " + robots.size() + " robot(s), " + tasks.size() + " pending task(s)";
    }


    // ########## Part 2 ############
    @Override
    public boolean addLocation(String location) {
        return false;
    }

    @Override
    public boolean connectLocations(String from, String to, int distance) {
        return false;
    }

    @Override
    public void completeTask() {

    }
}
