import java.util.ArrayList;
import java.util.List;

public class Lecturer extends Researcher {

    private List<Course> courses;

    public Lecturer() {
        super();
        this.courses = new ArrayList<>();
    }

    public Lecturer(String socialSecurityNumber, String name, String email, String researchArea) {
        super(socialSecurityNumber, name, email, researchArea);
        this.courses = new ArrayList<>();
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public void addCourse(Course course) {
        courses.add(course);
    }
}