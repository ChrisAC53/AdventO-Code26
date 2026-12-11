import java.io.*;
import java.util.*;

public class Day2 {
    private static final Map<Character, Integer> WAYPOINTS = Map.of(
        'r', 6,
        'o', 1,
        'y', 2,
        'g', 3,
        'b', 4,
        'v', 5
    );
    

    public static void main(String[] args) {
        var day2 = new Day2();
        day2.process();
    }

    /**
     * Reads robot's program (/ pathing) from file
     * Then calculates distance the robot travel by doing some interesting math shennanigans
     */
    private void process(){
        int distance = 0;
        try(var in = new BufferedReader(new FileReader("data/inputday2.txt"))){
            int currChar;
            int prevPosition = 6; //default to 6 because robot starts at waypoint r
            int newPosition;
            while((currChar = in.read()) != -1){
                newPosition = WAYPOINTS.get((char) currChar);
                distance += moveBot(prevPosition, newPosition);
                prevPosition = newPosition;
            }
        } catch (IOException e){
            System.out.println("File reading died");
            System.exit(1);
        }

        System.out.println("Robot moved " + distance + " plural form of primary elven metric of distance");
    }

    /**
     * Calculates the difference between the new potential robot position and old position
     * If its negative, we need to wrap it around 
     * @param start: starting robot position
     * @param end: ending robot position
     * @return the distance robot had to travel to get to new position/waypoint
     */
    private static int moveBot(int start, int end){
        if(start == end){ //Our starting waypoint color is same as end, so must travel 6
            return 6;
        }
        int distance = end - start;
        //If distance is negative, add 6 to make it wrap around
        return (distance < 0) ? distance + 6 : distance;
    }
}
