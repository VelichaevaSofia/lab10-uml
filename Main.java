import java.util.Date;

public class Main {
    public static void main(String[] args) {
        University university = new University(150);
        System.out.println(" Университет ");
        System.out.println("Количество сотрудников: " + university.getNumberOfEmployees());

        Faculty faculty = new Faculty("Факультет информационных технологий");
        university.addFaculty(faculty);
        System.out.println("\n Факультет ");
        System.out.println("Название: " + faculty.getName());

        Dean dean = new Dean("123456789", "Романов Егор Алексеевич", "dean@university.ru");
        faculty.setDean(dean);
        System.out.println("\n Декан ");
        System.out.println("ФИО: " + dean.getName());
        System.out.println("SSN: " + dean.getSocialSecurityNumber());
        System.out.println("Email: " + dean.getEmail());

        Institute institute = new Institute("Кафедра программирования", "ул. Примерная, 1");
        faculty.addInstitute(institute);
        System.out.println("\n Кафедра ");
        System.out.println("Название: " + institute.getName());
        System.out.println("Адрес: " + institute.getAddress());

        Researcher researcher = new Researcher("987654321", "Романов Иван Иванович",
                "romanov@university.ru", "Искусственный интеллект");
        researcher.addInstitute(institute);
        System.out.println("\n Научный сотрудник ");
        System.out.println("ФИО: " + researcher.getName());
        System.out.println("Область исследований: " + researcher.getResearchArea());
        System.out.println("Количество кафедр: " + researcher.getInstitutes().size());

        Project project = new Project("AI Research", new Date(), new Date(), 120);
        researcher.addProject(project);
        System.out.println("\n Проект ");
        System.out.println("Название: " + project.getName());
        System.out.println("Часы: " + project.getHours());
        System.out.println("Количество проектов: " + researcher.getProjects().size());

        Lecturer lecturer = new Lecturer("111222333", "Сидорова Анна Сергеевна",
                "sidorova@university.ru", "Машинное обучение");
        Course course = new Course("CS101", "Введение в программирование", 4);
        lecturer.addCourse(course);
        System.out.println("\n Преподаватель ");
        System.out.println("ФИО: " + lecturer.getName());
        System.out.println("Область исследований: " + lecturer.getResearchArea());
        System.out.println("Количество курсов: " + lecturer.getCourses().size());
        System.out.println("Курс: " + course.getName() + " (" + course.getUniqueNumber() + ")");
        System.out.println("Часов в неделю: " + course.getWeeklyDuration());

        AdministrativeStaff admin = new AdministrativeStaff("444555666", "Котлова Мария Ивановна",
                "kotlova@university.ru");
        System.out.println("\n Административный персонал ");
        System.out.println("ФИО: " + admin.getName());
        System.out.println("Email: " + admin.getEmail());

        System.out.println("\n Итог ");
        System.out.println("Факультетов в университете: " + university.getFaculties().size());
        System.out.println("Кафедр на факультете: " + faculty.getInstitutes().size());
    }
}