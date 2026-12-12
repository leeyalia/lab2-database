import model.AccessCard;
import model.Department;
import model.Employee;

import java.time.LocalDate;

public class Main {
    public static void main() {
        Department sales = new Department(1, "Sales", "Stockholm");
        Department it = new Department(2, "IT", "Göteborg");
        Department hr = new Department(3, "HR", "Malmö");

        Employee anna = new Employee(1, "Anna", "Bee", "anna@gmail.com",
                LocalDate.of(2020, 3, 15), sales);
        Employee erik = new Employee(2, "Erik", "Lind", "erik@gmail.com",
                LocalDate.of(2021, 6, 1), sales);
        Employee sara = new Employee(3, "Sara", "Brown", "sara@gmail.com",
                LocalDate.of(2019, 11, 20), it);
        Employee johan = new Employee(4, "Johan", "Nilsson", "johan@gmail.com",
                LocalDate.of(2022, 1, 10), it);
        Employee lisa = new Employee(5, "Lisa", "Smith", "lisa@gmail.com",
                LocalDate.of(2023, 8, 25), it);

        anna.setAccessCard(new AccessCard(1, "CARD-1001",
                LocalDate.of(2020, 3, 16), LocalDate.of(2027, 3, 15)));
        sara.setAccessCard(new AccessCard(2, "CARD-1002",
                LocalDate.of(2019, 11, 21), LocalDate.of(2026, 11, 20)));
        johan.setAccessCard(new AccessCard(3, "CARD-1003",
                LocalDate.of(2022, 01, 10), LocalDate.of(2027, 01, 10)));

        IO.println("=== Employees ===");
        for (Employee e : new Employee[] { anna, erik, sara, johan, lisa }) {
            IO.println(e);
        }

        IO.println("\n=== Departments ===");
        IO.println(sales);
        IO.println(it);
        IO.println(hr + " (no employees)");
    }
}