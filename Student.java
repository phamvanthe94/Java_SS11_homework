package SS11_ex02;

public class Student {
    // Field
    private String name;
    private int age;
    private double grade;
    // Constructor

    public Student() {
    }

    public Student(String name, int age, double grade) {
        this.name = name;
        this.age = age;
        this.grade = grade;
    }
// Method

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }

    @Override
    public String toString() {
        return "Student [Tên : " + name + ", Tuổi: " + age + ", Điểm: " + grade + "]";
    }
}
