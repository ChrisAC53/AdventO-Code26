import java.io.*;
import java.util.*;


public class day1 {
    private HashMap<Integer, Integer> containers;
    

    public static void main(String[] args) {
        var day1 = new day1();
        day1.input();
        day1.identifyToys();
    }

    
    public void input(){
        try(var in = new BufferedReader(new FileReader("/data/inputday1.txt"))){
            Integer line;
            while((line = Integer.valueOf(in.readLine())) != null){
                if(containers.containsKey(line))
                    containers.put(line, containers.get(line) + 1);
                else
                    containers.put(line, 1);
            }
        } catch (IOException e){
            e.printStackTrace();
            System.out.println("uh, file reading problem?");
            System.exit(1);
        }
    }

    /**
     * Sorts a list of container ids by their recurrence in a data set using streams
     * The three most recurring toys will be -- according to the elves (which we should
     * probably not trust) -- contraptions, gizmos, and apparatuses.
     */
    public void identifyToys(){
        var sortedContainers = containers.entrySet().stream().sorted(Map.Entry.comparingByValue()).map(Map.Entry::getKey).toList();
        System.out.println("The following three containers are our contraptions, gizmos, & apparatuses");
        for (int i = 0; i < 3; i++) {
            System.out.println("Container #" + i + " id: " + sortedContainers.get(i));
        }
    }
}
