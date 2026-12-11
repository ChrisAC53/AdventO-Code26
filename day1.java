import java.io.*;
import java.util.*;


public class day1 {
    private HashMap<Integer, Integer> containers = new HashMap<>();
    

    public static void main(String[] args) {
        var day1 = new day1();
        day1.input();
        day1.identifyToys();
    }

    
    public void input(){
        try(var in = new BufferedReader(new FileReader("data/inputday1.txt"))){
            String line;
            while((line = in.readLine()) != null){
                int id = Integer.parseInt(line);
                if(containers.containsKey(id))
                    containers.put(id, containers.get(id) + 1);
                else
                    containers.put(id, 1);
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
        var sortedContainersDescending = containers.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder())).map(Map.Entry::getKey).toList();
        var sortedContainersAscending = containers.entrySet().stream().sorted(Map.Entry.comparingByValue()).map(Map.Entry::getKey).toList();
        System.out.println("The following three containers are our contraptions, gizmos, & apparatuses");
        int total = 1;
        for (int i = 0; i < 3; i++) {
            System.out.println("Container #" + i + " id: " + sortedContainersDescending.get(i));
            total *= sortedContainersDescending.get(i);
        }
        System.out.println("Total: " + total);

        System.out.println("The following are our three least common containers (for part 2)");
        int totalLeast = 1;
        for (int i = 0; i < 3; i++) {
            System.out.println("Container #" + i + " id: " + sortedContainersAscending.get(i));
            totalLeast *= sortedContainersAscending.get(i);
        }
        System.out.println("Total: " + totalLeast);
    }
}
