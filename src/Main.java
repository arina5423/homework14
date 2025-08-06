import java.util.Objects;

public class Main {
    private static Employee[] employees = new Employee[10];

    public static void main(String[] args) {
        employees[0] = new Employee("Иванов Иван Иванович", 1, 50000);
        employees[1] = new Employee("Петров Петр Петрович", 2, 60000);
        employees[2] = new Employee("Сидоров Сидор Сидорович", 3, 45000);
        employees[3] = new Employee("Кузнецова Анна Михайловна", 4, 70000);
        employees[4] = new Employee("Смирнов Алексей Владимирович", 5, 55000);

        printAllEmployees();

        System.out.println();
        System.out.println("Сумма затрат на ЗП: " + calculateTotalSalary());
        System.out.println("Сотрудник с минимальной ЗП: " + findEmployeeWithMinSalary());
        System.out.println("Сотрудник с максимальной ЗП: " + findEmployeeWithMaxSalary());
        System.out.println("Средняя ЗП: " + calculateAverageSalary());
        System.out.println();
        System.out.println("ФИО всех сотрудников:");
        printAllEmployeesNames();
    }

    static class Employee {
        private static int counter = 1;

        private final int id;
        private final String fullName;
        private int department;
        private double salary;

        public Employee(String fullName, int department, double salary) {
            this.id = counter++;
            this.fullName = fullName;
            this.department = department;
            this.salary = salary;
        }

        public int getId() {
            return id;
        }

        public String getFullName() {
            return fullName;
        }

        public int getDepartment() {
            return department;
        }

        public double getSalary() {
            return salary;
        }

        public void setDepartment(int department) {
            this.department = department;
        }

        public void setSalary(double salary) {
            this.salary = salary;
        }

        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Employee employee = (Employee) o;
            return id == employee.id &&
                    department == employee.department &&
                    Double.compare(employee.salary, salary) == 0 &&
                    Objects.equals(fullName, employee.fullName);
        }

        public int hashCode() {
            return Objects.hash(id, fullName, department, salary);
        }

        public String toString() {
            return "Employee{" +
                    "id=" + id +
                    ", fullName='" + fullName + '\'' +
                    ", department=" + department +
                    ", salary=" + salary +
                    '}';
        }
    }

    public static void printAllEmployees() {
        System.out.println("Список всех сотрудников:");
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] != null) {
                System.out.println(employees[i]);
            }
        }
    }
    public static double calculateTotalSalary() {
        double total = 0;
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] != null) {
                total += employees[i].getSalary();
            }
        }
        return total;
    }
    public static Employee findEmployeeWithMinSalary() {
        Employee minSalaryEmployee = null;
        double minSalary = Double.MAX_VALUE;

        for (int i = 0; i < employees.length; i++) {
            if (employees[i] != null && employees[i].getSalary() < minSalary) {
                minSalary = employees[i].getSalary();
                minSalaryEmployee = employees[i];
            }
        }
        return minSalaryEmployee;
    }

    public static Employee findEmployeeWithMaxSalary() {
        Employee maxSalaryEmployee = null;
        double maxSalary = Double.MIN_VALUE;

        for (int i = 0; i < employees.length; i++) {
            if (employees[i] != null && employees[i].getSalary() > maxSalary) {
                maxSalary = employees[i].getSalary();
                maxSalaryEmployee = employees[i];
            }
        }
        return maxSalaryEmployee;
    }
    public static double calculateAverageSalary() {
        int count = 0;
        double total = 0;

        for (int i = 0; i < employees.length; i++) {
            if (employees[i] != null) {
                count++;
                total += employees[i].getSalary();
            }
        }

        return count > 0 ? total / count : 0;
    }

    public static void printAllEmployeesNames() {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] != null) {
                System.out.println(employees[i].getFullName());
            }
        }
    }
}