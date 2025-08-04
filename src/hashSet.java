import java.util.*;

public class hashSet {
    public static void main(String[] args) {
        Set<Student> set = new HashSet<>();
        set.add( new Student("Sail", 21));
        set.add( new Student("Samantha", 24));
        set.add( new Student("Amanta", 25));

        Student s1 = new Student("Saman", 22);
        Student s2 = new Student("Thapa", 22);
        System.out.println(s1.equals(s2));
        System.out.println(set);




//        Set <Integer> set = new HashSet<>();
//        Set <Integer> set = new LinkedHashSet<>();
//        Set <Integer> set = new TreeSet<>();
//        set.add(4);
//        set.add(2);
//        set.add(1);
//        set.add(3);
//        System.out.println(set);
//        set.add(4);
//        System.out.println(set);
//        set.remove(2);
//        System.out.println(set);
//        System.out.println(set.contains(2));

    }


}
