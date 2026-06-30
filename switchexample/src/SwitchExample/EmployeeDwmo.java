package SwitchExample;

public class EmployeeDwmo {
    private int empId;
    private String empName;
    static String empDept;

    // Static block
    static {
        System.out.println("This is a static block statement");
    }

    // Non-parameterized constructor
    EmployeeDwmo() {
        empId = 1001;
        empName = "tanu";
        System.out.println("Statements from non-parameterized constructor");
    }

    // Parameterized constructor
    EmployeeDwmo(int Id, String name) {
        empId = Id;
        empName = name;
        System.out.println("Statements from parameterized constructor");
    }

    void display() {
        System.out.println("The emp ID is " + empId);
        System.out.println("The emp Name is " + empName);
    }

    static void result() {
        System.out.println("This is static method used in EmployeeDwmo");
    }
}

// Separate class with main method
class Static_Main {
    public static void main(String[] args) {
        EmployeeDwmo e1 = new EmployeeDwmo();   // calls default constructor
        e1.display();

        EmployeeDwmo e2 = new EmployeeDwmo(2002, "sony"); // calls parameterized constructor
        e2.display();

        // Calling static method
        EmployeeDwmo.result();
    }
}
