
public interface iRobotRescue {

	/**************************** PART 1 ****************************/
	/*
	* Create robot with given parameters: name, location, battery.
	*
	* @param name
	* @param location
	* @param battery
	*
	*/	
	public boolean addRobot(String name, String location, int battery);
	
	/*
	* Create task with given parameters: description, location, priority.
	*
	* @param description
	* @param location
	* @param priority
	*
	*/
	public boolean addTask(String description, String location, int priority);
	
	/*
	* Print all robots with battery/energy level above the minimum.
	*
	* @param minEnergy
	*
	*/
	public void printAvailableRobots(int minEnergy);
	
	/*
	* Print all unfinished tasks in the system, ordered by their priority.
	*/
	public void printPendingTasks();
	
	/*
	* Recharge given robot. Increase its battery/energy by a given amount.
	* 
	* @param energy
	* 
	*/	
	public void rechargeRobot(String robotName, int energy);
	
	
	/**************************** PART 2 ****************************/
	
	/*
	* Define a location in the research facility.
	* 
	* @param location
	* 
	*/	
	public boolean addLocation(String location);
	
	/*
	* Connect two locations, preserving information about their distance.
	* 
	* @param from
	* @param to
	* @param distance
	* 
	*/
	public boolean connectLocations(String from, String to, int distance);
		
	/*
	* Complete the task with the highest priority by the closest available robot.
	*  
	*/
	public void completeTask();	
}