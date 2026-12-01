/**
 * Author: Your Name
 * Description: Entry point and test suite for Part 1 of the Robot Rescue system.
 */

public class Main {

    /**
     * Runs test cases covering Part 1 functionality and edge cases.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        RobotRescueSystem system = new RobotRescueSystem();

        System.out.println("=== 1. Initial Empty System State ===");
        System.out.println(system);
        system.printAvailableRobots(20);
        system.printPendingTasks();

        System.out.println("\n=== 2. Adding Robots & Battery Clamping ===");
        system.addRobot("R1", "LabA", 85);
        system.addRobot("R2", "Storage1", 120); // Should clamp to 100
        system.addRobot("R3", "MedicalBay", -15); // Should clamp to 0
        system.addRobot("R4", "LabB", 45);
        System.out.println(system);

        System.out.println("\n=== 3. Available Robots (minEnergy = 40) ===");
        system.printAvailableRobots(40);

        System.out.println("\n=== 4. Adding Tasks & Priority Ordering ===");
        system.addTask("Deliver medkit", "MedicalBay", 5);
        system.addTask("Coolant leak check", "ReactorRoom", 10);
        system.addTask("Restock shelves", "Storage1", 2);
        system.addTask("Inspect sensors", "LabA", 10);
        System.out.println(system);

        System.out.println("\n=== 5. Pending Tasks (Highest Priority First) ===");
        //system.printPendingTasks();

        System.out.println("\n=== 6. Recharging Robots & Capping at 100 ===");
        system.rechargeRobot("R3", 30); // 0 -> 30
        system.rechargeRobot("R2", 25); // 100 -> stays 100
        system.rechargeRobot("UnknownBot", 50); // Should safely do nothing
        system.printAvailableRobots(20);

        System.out.println("\n=== 7. Verify Tasks Were Not Lost After Printing ===");
        //system.printPendingTasks();
    }
}