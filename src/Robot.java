/**
 * Author: Your Name
 * Description: Represents a rescue robot in the facility with a name, current
 * location, and battery/energy level between 0 and 100.
 */
public class Robot {

    private String name;
    private String location;
    private int battery;
    private static final int MAX_BATTERY = 100;
    private static final int MIN_BATTERY = 0;

    public Robot(String name, String loc, int battery) {
        this.name = name;
        this.location = loc;

        if (battery > MAX_BATTERY) {
            this.battery = MAX_BATTERY;
        } else if (battery < MIN_BATTERY) {
            this.battery = MIN_BATTERY;
        } else {
            this.battery = battery;
        }
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public int getBattery() {
        return battery;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    //TODO: this needs adjustment for edge cases clamping values to 0 and 100.
    public void adjustBattery(int amount) {
        if (this.battery + amount > MAX_BATTERY) {
            this.battery = MAX_BATTERY;
        } else {
            this.battery = this.battery + amount;
        }
    }

    public String toString() {
        String state = "Robot: " + this.name + ", " + this.location + ", " + this.battery;
        return state;
    }

}
