
import java.util.HashMap;

public class StudentHashMap {
    public static void main(String[] args) {

        HashMap<Integer, String> students = new HashMap<>();

        students.put(101, "Thamarai");
        students.put(102, "Priya");
        students.put(103, "Kavi");
        students.put(104, "Divya");

        System.out.println("Student Details:");

        for(Integer rollNo : students.keySet()) {
            System.out.println("Roll Number: " + rollNo);
            System.out.println("Student Name: " + students.get(rollNo));
        }
    }
}
