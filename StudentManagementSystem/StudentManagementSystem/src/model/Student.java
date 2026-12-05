package model;

public class Student {
    private int studentId;
    private String name;
    private int age;
    private String gender;
    private String email;
    private String phone;
    private String department;
    private String course;

    public Student(int studentId, String name, int age, String gender,
                   String email, String phone, String department, String course) {
        this.studentId = studentId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.email = email;
        this.phone = phone;
        this.department = department;
        this.course = course;
    }

    public int getStudentId() { return studentId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getGender() { return gender; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getDepartment() { return department; }
    public String getCourse() { return course; }

    public void setStudentId(int studentId) { this.studentId = studentId; }
    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setGender(String gender) { this.gender = gender; }
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setDepartment(String department) { this.department = department; }
    public void setCourse(String course) { this.course = course; }
}
