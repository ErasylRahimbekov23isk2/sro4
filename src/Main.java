
abstract class Employee {
    protected String name;
    protected double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }


    public abstract void work();
    public abstract void introduce();
}


class Developer extends Employee {
    private String programmingLanguage;

    public Developer(String name, double salary, String programmingLanguage) {
        super(name, salary);
        this.programmingLanguage = programmingLanguage;
    }

    @Override
    public void work() {
        System.out.println(name + " пишет код на языке " + programmingLanguage + ".");
    }

    @Override
    public void introduce() {
        System.out.println("Я разработчик. Меня зовут " + name + ", моя зарплата " + salary + ".");
    }
}


class Manager extends Employee {
    private int teamSize;

    public Manager(String name, double salary, int teamSize) {
        super(name, salary);
        this.teamSize = teamSize;
    }

    @Override
    public void work() {
        System.out.println(name + " управляет командой из " + teamSize + " человек.");
    }

    @Override
    public void introduce() {
        System.out.println("Я менеджер. Меня зовут " + name + ", моя зарплата " + salary + ".");
    }
}


public class Main {
    public static void main(String[] args) {


        Employee dev1 = new Developer("Алексей", 250000, "Java");
        Employee dev2 = new Developer("Марина", 230000, "Python");
        Employee manager = new Manager("Игорь", 300000, 5);

        
        Employee[] employees = {dev1, dev2, manager};

        for (Employee e : employees) {
            e.introduce();
            e.work();
            System.out.println();
        }
    }
}

