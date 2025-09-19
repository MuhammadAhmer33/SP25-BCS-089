public class StudentTest {
    public static void main(String[] args) {
       
        Date d1 = new Date("12", "05", "2003");
        Date d2 = new Date("07", "11", "2002");
        Date d3 = new Date("12", "05", "2003");

                Student s1 = new Student("Ali", "Male", d1, "Lahore");
        Student s2 = new Student("SP25-BCS-999", "Sara", "Female", d2, "Karachi");
        Student s3 = new Student(s1); // copy constructor

               System.out.println("----- Student Details -----");
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);

                System.out.println("----- Equality Check -----");
        if (s1.equals(s3)) {
            System.out.println("Student 1 and Student 3 are equal.");
        } else {
            System.out.println("Student 1 and Student 3 are NOT equal.");
        }

        if (s1.equals(s2)) {
            System.out.println("Student 1 and Student 2 are equal.");
        } else {
            System.out.println("Student 1 and Student 2 are NOT equal.");
        }
    }
}