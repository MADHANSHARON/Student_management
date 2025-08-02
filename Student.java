public class Student extends Person {
    private String course;

    public Student(long id, String name, int age, String course) {
        super(id, name, age);
        this.course = course;
    }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    public String getDetails() {
        return super.getDetails() + ", Course: " + course;
    }
}

