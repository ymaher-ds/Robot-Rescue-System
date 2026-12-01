public class RobotRescueSystem implements iRobotRescue{
    @Override
    public boolean addRobot(String name, String location, int battery) {
        return false;
    }

    @Override
    public boolean addTask(String description, String location, int priority) {
        return false;
    }

    @Override
    public void printAvailableRobots(int minEnergy) {

    }

    @Override
    public void printPendingTasks() {

    }

    @Override
    public void rechargeRobot(String robotName, int energy) {

    }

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
