package model;

public class Department {
    private final int id;
    private final String name;
    private final String officeLocation;

    public Department(int id, String name, String officeLocation) {
        this.id = id;
        this.name = name;
        this.officeLocation = officeLocation;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getOfficeLocation() { return officeLocation; }

    @Override
    public String toString() {
        return name + " (" + officeLocation + ")";
    }
}