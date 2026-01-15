import java.util.Scanner;

// Base interface
interface Employee {
    void getDetails();
}

// Derived interface
interface Manager1 extends Employee {
    void getDeptDetails();
}

// Implementing class
class Head implements Manager1 {

    int empId, deptId;
    String empName, deptName;

    @Override
    public void getDetails() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter employee id: ");
        empId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter employee name: ");
        empName = sc.nextLine();
    }

    @Override
    public void getDeptDetails() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter department id: ");
        deptId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter department name: ");
        deptName = sc.nextLine();
    }

    void display() {
        System.out.println("Employee id - " + empId);
        System.out.println("Employee name - " + empName);
        System.out.println("Department id - " + deptId);
        System.out.println("Department name - " + deptName);
    }

    public static void main(String[] args) {
        Head h = new Head();
        h.getDetails();        // method used
        h.getDeptDetails();    // method used
        h.display();
    }
}
