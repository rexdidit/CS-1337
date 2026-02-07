public class StudentCreator {
    public static void main(String[] args)
     {
        Student s = new Student("Bob Smith", 15);
        System.out.println("Name: " + s.getName());
        System.out.println("Age: " + s.getAge());
        System.out.println("Schooling Level: " + s.getSchoolingLevel());
    }
}
