package Basic;

abstract class Employee {
    String name;
    int salary;

    abstract void totalSalary();
}


// Manager:
class Manager extends Employee {
    int bonus;

    Manager(String name, int salary, int bonus){
        this.name = name;
        this. salary = salary;
        this. bonus = bonus;
    }

    int getBonus(){
        return bonus;
    }

    @Override
    void totalSalary(){
        System.out.println("Manager total salary: "+(salary+bonus));
    }
}

// Developer:
class Developer extends Employee{
    int overtime_pay;

    Developer(String name, int salary, int overtime_pay){
        this.name = name;
        this.salary = salary;
        this.overtime_pay = overtime_pay;
    }

    int getOvertime_pay(){
        return overtime_pay;
    }

    @Override
    void totalSalary(){
        System.out.println("Developer total salary: "+(salary+overtime_pay));
    }
}


// Test:
public class Main1 {
    public static void main(String[] args) {
        Manager manager = new Manager("Arman", 30000, 2000);
        //System.out.println(manager.getBonus());
        manager.totalSalary();


        Developer developer = new Developer("Shishir", 25000, 5000);
        //System.out.println(developer.overtime_pay);
        developer.totalSalary();

    }
}
