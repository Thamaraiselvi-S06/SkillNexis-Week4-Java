
import java.util.ArrayList;

public class StudentList {
    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<>();

        students.add("Thamarai");
        students.add("Priya");
        students.add("Kavi");
        students.add("Divya");

        System.out.println("Student Names:");

        for(String name : students) {
            System.out.println(name);
        }
    }
}
