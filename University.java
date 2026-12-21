import java.util.ArrayList;
import java.util.List;

public class University {

	private int numberOfEmployees;
	private List<Faculty> faculties;

	public University() {
		this.faculties = new ArrayList<>();
	}

	public University(int numberOfEmployees) {
		this.numberOfEmployees = numberOfEmployees;
		this.faculties = new ArrayList<>();
	}

	public int getNumberOfEmployees() {
		return numberOfEmployees;
	}

	public void setNumberOfEmployees(int numberOfEmployees) {
		this.numberOfEmployees = numberOfEmployees;
	}

	public List<Faculty> getFaculties() {
		return faculties;
	}

	public void setFaculties(List<Faculty> faculties) {
		this.faculties = faculties;
	}

	public void addFaculty(Faculty faculty) {
		faculties.add(faculty);
	}
}