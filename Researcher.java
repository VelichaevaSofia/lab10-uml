import java.util.ArrayList;
import java.util.List;

public class Researcher extends Employee {

	private String researchArea;
	private List<Institute> institutes;
	private List<Project> projects;

	public Researcher() {
		super();
		this.institutes = new ArrayList<>();
		this.projects = new ArrayList<>();
	}

	public Researcher(String socialSecurityNumber, String name, String email, String researchArea) {
		super(socialSecurityNumber, name, email);
		this.researchArea = researchArea;
		this.institutes = new ArrayList<>();
		this.projects = new ArrayList<>();
	}

	public String getResearchArea() {
		return researchArea;
	}

	public void setResearchArea(String researchArea) {
		this.researchArea = researchArea;
	}

	public List<Institute> getInstitutes() {
		return institutes;
	}

	public void setInstitutes(List<Institute> institutes) {
		this.institutes = institutes;
	}

	public void addInstitute(Institute institute) {
		institutes.add(institute);
	}

	public List<Project> getProjects() {
		return projects;
	}

	public void setProjects(List<Project> projects) {
		this.projects = projects;
	}

	public void addProject(Project project) {
		projects.add(project);
	}
}