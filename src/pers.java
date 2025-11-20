class pers {
    String name;
    int age;

    pers(){
        name = "Dalima Negi";
        age = 21;
    }
    pers(String name,int age){
        this.name=name;
        this.age = age;
    }
}
class employeee extends pers{
    int empID;
    long salary;
    employeee(){
        super();
        empID = 101;
        salary = 60000;
    }
    employeee(String name,int age, int empID, long salary){
        super(name, age);
        this.empID=empID;
        this.salary=salary;
    }
    void displayDetails(){
        System.out.println("Name: "+ name);
        System.out.println("age: "+ age);
        System.out.println("Employee ID: "+ empID);
        System.out.println("Salary: "+ salary);
    }
}
class office{
    public static void main(String[] args) {
        employeee e1 = new employeee();
        e1.displayDetails();
        System.out.println();
        employeee e2 = new employeee("Ronit",22, 102,55000);
        e2.displayDetails();
    }
}
