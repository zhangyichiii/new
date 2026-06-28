package extends6constructor;

import extends1demo.people;

public class Teacher extends people {
    private String course;

    public Teacher(String name, String course, char sex) {
        super(name,sex);
        this.course=course;
    }

    public Teacher(String name, char sex) {
        super(name,sex);
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }
}
