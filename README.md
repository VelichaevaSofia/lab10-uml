# lab10-uml
Лабораторная работа 10. UML моделирование и реинжиниринг

Информационная система университета (University Information System)
Моделирование классов, наследования, композиций и ассоциаций с помощью UML

## Структура проекта
### Классы:
- **University** - университет 
- **Faculty** - факультет 
- **Institute** - кафедра
- **Employee** - базовый класс сотрудника
- **Researcher** - научный сотрудник 
- **Lecturer** - преподаватель 
- **AdministrativeStaff** - административный персонал
- **Dean** - декан 
- **Project** - проект
- **Course** - учебный курс

### Отношения:
- **Наследование:** AdministrativeStaff, Dean, Researcher - Employee; Lecturer - Researcher
- **Композиция:** University - Faculty, Faculty - Institute
- **Ассоциации:** Faculty-Dean (1:1), Researcher-Institute (1..*), Researcher-Project (0..*), Lecturer-Course (0..*)

### Исходная UML-диаграмма классов
![Исходная диаграмма классов](diagram_original.png)

### Диаграмма обратного реинжиниринга
![Диаграмма обратного реинжиниринга](diagram_reverse.png)

### Диаграмма состояний (Project)
![Диаграмма состояний](диаграмма%20состояний.png)

### Диаграмма последовательностей (Add Faculty)
![Диаграмма последовательностей](диаграмма%20последовательностей.png)

