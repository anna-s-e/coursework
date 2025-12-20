public class EmployeeBook {
    private Employee[] employees;

    public EmployeeBook() {
        this.employees = new Employee[10];
    }

    public void printAllEmployees() {
        for (Employee employee : employees) {
            if (employee == null) {
                break;
            }
            System.out.println(employee.toString());
        }
    }

    public double calculateAverageSalary() {

        int totalSalary = 0;
        int count = 0;

        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                break;
            }
            totalSalary += employees[i].getSalary();
            count++;
        }
        return count > 0 ? (double) totalSalary / count : 0;
    }

    public void calculateTaxes(String taxType) {
        System.out.println("Расчет налогов (" + taxType + "):");

        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                break;
            }

            double tax = calculateTaxForEmployee(employees[i], taxType);
            System.out.println(employees[i].getName() + " " + employees[i].getSurname() +
                    " - Зарплата: " + employees[i].getSalary() +
                    ", Налог: " + tax);
        }
    }

    private double calculateTaxForEmployee(Employee employee, String taxType) {
        switch (taxType.toUpperCase()) {
            case "PROPORTIONAL":
                return employee.getSalary() * 0.13;

            case "PROGRESSIVE":
                int salary = employee.getSalary();
                if (salary <= 150) {
                    return salary * 0.13;
                } else if (salary <= 350) {
                    return salary * 0.17;
                } else {
                    return salary * 0.21;
                }
            default:
                return 0;
        }
    }

    public void indexDepartmentSalary(int department, double percentage) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                break;
            }

            if (employees[i].getDepartment() == department) {
                int currentSalary = employees[i].getSalary();
                int newSalary = (int) (currentSalary * (1 + percentage / 100));

                if (newSalary == currentSalary) {
                    continue;
                }

                employees[i].setSalary(newSalary);
                System.out.println("Зарплата сотрудника " + employees[i].getName() +
                        " проиндексирована: " + currentSalary + " -> " + newSalary);
            }
        }
    }

    public void findFirstEmployeeInDepartment(int department, int minSalary) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                break;
            }

            if (employees[i].getDepartment() == department &&
                    employees[i].getSalary() > minSalary) {

                System.out.print("Найден сотрудник (индекс " + i + "): ");
                employees[i].printShortInfo();
                break;
            }
        }
    }

    public void findEmployeesWithSalaryLessThan(int wage, int employeeNumber) {
        int count = 0;
        int index = 0;

        while (index < employees.length && count < employeeNumber) {
            if (employees[index] == null) {
                break;
            }

            if (employees[index].getSalary() < wage) {
                System.out.print("Сотрудник " + (count + 1) + ": ");
                employees[index].printShortInfo();
                count++;
            }
            index++;

            if (count >= employeeNumber) {
                break;
            }
        }
    }

    public boolean containsEmployee(Employee employee) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                break;
            }

            if (employees[i].equals(employee)) {
                return true;
            }
        }
        return false;
    }

    public boolean addEmployee(Employee employee) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                employees[i] = employee;
                return true;
            }
        }
        return false;
    }

    public Employee getEmployeeById(int id) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                break;
            }

            if (employees[i].getId() == id) {
                return employees[i];
            }
        }
        return null;
    }

    public int getCurrentSize() {
        int count = 0;
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                break;
            }
            count++;
        }
        return count;
    }
}