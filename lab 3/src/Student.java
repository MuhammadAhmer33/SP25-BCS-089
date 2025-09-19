// Student.java
// Represents a student with ID, name, gender, DOB, and address
public class Student {
    private static int counter = 1; // used for auto-generated IDs

    private String studentId;
    private String name;
    private String gender;
    private Date dateOfBirth;
    private String address;

    // Default constructor
    public Student() {
        this.studentId = generateId();
        this.name = "Unknown";
        this.gender = "Unknown";
        this.dateOfBirth = new Date("01", "01", "2000");
        this.address = "Unknown";
    }

    // Parameterized constructor with all attributes
    public Student(String studentId, String name, String gender, Date dateOfBirth, String address) {
        this.studentId = studentId;
        this.name = name;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        this.address = address;
    }

       public Student(String name, String gender, Date dateOfBirth, String address) {
        this.studentId = generateId();
        this.name = name;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        this.address = address;
    }

        public Student(Student other) {
        this.studentId = other.studentId;
        this.name = other.name;
        this.gender = other.gender;
        this.dateOfBirth = other.dateOfBirth;
        this.address = other.address;
    }

       private String generateId() {
        return String.format("SP25-BCS-%03d", counter++);
    }

        public boolean equals(Student other) {
        return this.studentId.equals(other.studentId) &&
               this.name.equals(other.name) &&
               this.gender.equals(other.gender) &&
               this.dateOfBirth.equals(other.dateOfBirth) &&
               this.address.equals(other.address);
    }

        @Override
    public String toString() {
        return String.format("ID: %s\nName: %s\nGender: %s\nDOB: %s\nAddress: %s\n",
                             studentId, name, gender, dateOfBirth, address);
    }
}