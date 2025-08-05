public class Employee {
    private int id;
    private String name;
    private String department;
    TrainingModule module;

    // Default constructor
    Employee() {
        this(0, "Unknown", "Unknown");
    }

    // Parameterized constructor
    Employee(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    void showDetails() {
        System.out.println("Name: " + name + " | ID: " + id + " | Department: " + department);
    }

    // Overloaded showDetails
    void showDetails(String extra) {
        showDetails();
        System.out.println(extra);
    }

    // Overloaded calculateBonus
    int calculateBonus(int base) {
        return base / 10; // 10% of base
    }

    int calculateBonus(int base, int rating) {
        return (base / 10) * rating; // higher rating → higher bonus
    }
}