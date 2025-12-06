import java.util.ArrayList;
import java.util.List;


interface Payable {
    double pay();
}


class Employee implements Payable {
    String name;
    double monthlySalary;

    Employee(String name, double monthlySalary) {
        this.name = name;
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double pay() {
        return monthlySalary;
    }
}


class Contractor implements Payable {
    String name;
    double hourlyRate;
    int hoursWorked;

    Contractor(String name, double hourlyRate, int hoursWorked) {
        this.name = name;
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double pay() {
        return hourlyRate * hoursWorked;
    }
}

public class PaymentDemo {

    public static void main(String[] args) {

        
        List<Payable> payroll = new ArrayList<>();

        payroll.add(new Employee("Andi", 5000000));          
        payroll.add(new Contractor("Budi", 50000, 80));      
        payroll.add(new Contractor("Cici", 70000, 60));      

        double totalPayment = 0;

        System.out.println("=== Payroll Polymorphism Demo ===");

        for (Payable p : payroll) {
            double salary = p.pay();   
            System.out.println("Payment: " + salary);
            totalPayment += salary;
        }

        System.out.println("-----------------------------");
        System.out.println("Total Payment: " + totalPayment);
    }
}