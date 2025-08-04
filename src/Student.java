import java.util.Objects;

public class Student implements Comparable<Student>{
    String name;
    int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Student { " + "name= '" + name + '\'' + ", age= " + age + " }";
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return age == student.age;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(age);
    }

    @Override
    public int compareTo(Student o) {
        return this.age - o.age;
    }
}

