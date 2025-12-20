public class Main {
    public static void main(String[] args) {
        EmployeeBook employeeBook = new EmployeeBook();

        System.out.println("1. " + employeeBook.addEmployee(
                new Employee("Иванов", " Иван", " Иванович", 1, 300)));

        System.out.println("2. " + employeeBook.addEmployee(
                new Employee("Петров", " Петр", " Петрович", 2, 200)));

        System.out.println("3. " + employeeBook.addEmployee(
                new Employee("Семёнов", " Семён", " Семёнович", 3, 250)));

        System.out.println("4. " + employeeBook.addEmployee(
                new Employee("Васильев", " Василий", " Васильевич", 4, 100)));

        System.out.println("5. " + employeeBook.addEmployee(
                new Employee("Дмитрев", " Дмитрий", " Дмитревич", 5, 100)));

        System.out.println("6. " + employeeBook.addEmployee(
                new Employee("Алексеев", " Алексей", " Алексеевич", 1, 120)));

        System.out.println("7. " + employeeBook.addEmployee(
                new Employee("Констанинов", " Константин", " Константинович", 2, 130)));

        System.out.println("8. " + employeeBook.addEmployee(
                new Employee("Александров", " Александр", " Александрович", 3, 150)));

        System.out.println("9. " + employeeBook.addEmployee(
                new Employee("Михайлов", " Михаил", " Михаилович", 4, 170)));

        System.out.println("10. " + employeeBook.addEmployee(
                new Employee("Антонов", " Антон", " Антонович", 5, 210)));

        // 11-я попытка (должна вернуть false, так как массив на 10 элементов)
        System.out.println("11. " + employeeBook.addEmployee(
                new Employee("Захаров", " Захар", " Захарович", 1, 100)));

        System.out.println("Количество сотрудников: " + employeeBook.getCurrentSize());

        System.out.println("Список сотрудников:");
        employeeBook.printAllEmployees();

        System.out.println("Средняя зарплата: " + employeeBook.calculateAverageSalary());

        System.out.println("Расчет налогов:");
        employeeBook.calculateTaxes("PROPORTIONAL");

        System.out.println("Индексация зарплаты в отделе 1 на 10%:");
        employeeBook.indexDepartmentSalary(1, 10);

        System.out.println("Поиск первого сотрудника в отделе 2 с зарплатой > 150:");
        employeeBook.findFirstEmployeeInDepartment(2, 150);

        System.out.println("Поиск первых 2 сотрудников с зарплатой < 200:");
        employeeBook.findEmployeesWithSalaryLessThan(200, 2);

    }
}