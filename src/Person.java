class Person {
    String name;
    int age;

    Person(String name, int age){
        this.name=name;
        this.age=age;
    }
}
class Employee extends Person{
    int empID;
    double empSalary;
    Employee(String name, int age,int empID,double empSalary){
        super(name,age);
        this.empID=empID;
        this.empSalary=empSalary;
    }
}
class Programmer extends Employee{
    String programmingLanguage;

    Programmer(String name, int age,int empID,double empSalary,String programmingLanguage){
        super(name,age,empID, empSalary);
        this.programmingLanguage = programmingLanguage;
    }
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Employee ID: " + empID);
        System.out.println("Salary: " + empSalary);
        System.out.println("Programming Language: " + programmingLanguage);
    }
}

class multiLevelInheritance{
    public static void main(String[] args) {
        Programmer p = new Programmer("Dalima Negi",21,0120,1000000,"Java");
        p.display();
    }
}

