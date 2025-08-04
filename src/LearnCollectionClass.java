import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LearnCollectionClass {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Sahil", 23));
        students.add(new Student("Samanth", 24));
        students.add(new Student("Samanth", 25));
        students.add(new Student("Samanth", 26));
        students.add(new Student("Samanth", 27));
        Student s1 = new Student("Samanth", 27);
        Student s2 = new Student("Samanth", 27);
        Collections.sort(students);
        System.out.println(students);

        System.out.println(s1.compareTo(s2));
        System.out.println(students);




//        List<Integer> list = new ArrayList<>();
//        list.add(10);
//        list.add(23);
//        list.add(34);
//        list.add(4);
//        list.add(51);
//        System.out.println("Min element: " + Collections.min(list));
//        System.out.println("Max element: " + Collections.max(list));
//        System.out.println(Collections.frequency(list, 10));
//        Collections.sort(list);
//        Collections.sort(list, Collections.reverseOrder());
//        System.out.println("Sorted list: " + list);

    }
}
