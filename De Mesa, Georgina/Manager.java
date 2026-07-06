public class Manager extends EmployeeI {
    
    int size;

    public Manager(int id, String name, double salary, int size) {
        super(id, name, salary);
        this.size = size;
    }
    
    @Override
    public void display() {
        super.display();
        System.out.println("Team Size: " + size);
    }

}
