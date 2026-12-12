package model;

import java.time.LocalDate;

public class Employee {
    private final int id;
    private final String firstName;
    private final String lastName;
    private final String email;
    private final LocalDate employmentDate;
    private final Department department;
    private AccessCard accessCard;

    public Employee(int id, String firstName, String lastName, String email,
                    LocalDate employmentDate, Department department) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.employmentDate = employmentDate;
        this.department = department;
    }

    public int getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public LocalDate getEmploymentDate() { return employmentDate; }
    public Department getDepartment() { return department; }
    public AccessCard getAccessCard() { return accessCard; }

    public void setAccessCard(AccessCard accessCard) {
        this.accessCard = accessCard;
    }

    @Override
    public String toString() {
        String card = (accessCard == null) ? "no card" : accessCard.toString();
        return firstName + " " + lastName + " | " + department + " | " + card;
    }
}