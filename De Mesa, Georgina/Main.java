public class Main {
    public static void main(String[] args) {
        EmployeeI emp = new EmployeeI(101, "Nicole", 30000);
        Manager mgr = new Manager(102, "Gabriel", 50000, 15);

        System.out.println("Employee");
        emp.display();

        System.out.println();

        System.out.println("Manager");
        mgr.display();
    }

}
