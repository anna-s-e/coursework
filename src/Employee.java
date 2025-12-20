import java.util.Arrays;
import java.util.Objects;

public class Employee {
    private static int counter = 0;

    private String surname;
    private String name;
    private String midlename;
    private int department;
    private int salary;
    private int id = 0;

    public Employee(String surname, String name, String midlename, int department, int salary) {
        this.id=counter++;
        this.surname = surname;
        this.name = name;
        this.midlename = midlename;
        this.department = department;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getSurname() {
        return surname;
    }

    public String getName() {
        return name;
    }

    public String getMidlename() {
        return midlename;
    }

    public int getDepartment() {
        return department;
    }

    public int getSalary() {
        return salary;
    }

    public void setDepartment(int department) {
        if (department >= 1 && department <= 5) {
            this.department = department;
        }
    }

    public void setSalary(int salary) {
        if (salary >= 50 && salary <= 450) {
            this.salary = salary;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return salary == employee.salary;
    }

    @Override
    public int hashCode() {
        return Objects.hash(salary);
    }

    public void printShortInfo() {
        System.out.println(name + " " + surname + " - Зарплата: " + salary);
    }

    @Override
    public String toString() {
        return "Сотрудник ID: " + id +
                " - " + surname + name + midlename +
                ", Отдел: " + department +
                ", Зарплата: " + salary;
    }
}
