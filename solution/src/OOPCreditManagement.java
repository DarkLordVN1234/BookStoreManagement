// Lớp cơ sở (base class) Person
class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void display() {
        System.out.println("Thông tin cá nhân:");
        System.out.println("  Tên: " + this.name);
        System.out.println("  Tuổi: " + this.age);
    }
}

class Employee extends Person {
    private String id;

    public Employee(String name, int age, String id) {
        super(name, age);
        this.id = id;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("  ID nhân viên: " + this.id);
    }

    public double calculateInterest(int amount) {
        System.out.println("Tính lãi suất với lãi suất mặc định (10%)");
        return amount * 0.10;
    }

    public double calculateInterest(int amount, double interestRate) {
        System.out.println("Tính lãi suất với lãi suất tùy chỉnh");
        return amount * interestRate;
    }
}

class Customer extends Person {
    private String address;

    public Customer(String name, int age, String address) {
        super(name, age);
        this.address = address;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("  Địa chỉ khách hàng: " + this.address);
    }
}

public class OOPCreditManagement {
    public static void main(String[] args) {
        System.out.println("=== Minh họa cho đối tượng Employee ===");
        Employee employee = new Employee("Nguyen Van A", 30, "EMP001");
        employee.display();

        double interest1 = employee.calculateInterest(5000000);
        System.out.println("Tiền lãi (lãi suất 10%): " + interest1);

        double interest2 = employee.calculateInterest(5000000, 0.05);
        System.out.println("Tiền lãi (lãi suất 5%): " + interest2);

        System.out.println("\n");

        System.out.println("=== Minh họa cho đối tượng Customer ===");
        Customer customer = new Customer("Le Thi B", 25, "123 Pham Van Dong, Hanoi");
        customer.display();
    }
}
