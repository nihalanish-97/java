public class Student {
    String name;
    int age;

    Student(String n, int a) {
        name = n;
        age = a;
    }

    public static void main(String[] args) {
        Student s = new Student("Nihal", 19);
        System.out.println("Name: " + s.name);
        System.out.println("Age: " + s.age);
    }
}
