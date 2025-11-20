public class employee {
    int empId;
    String eName;
    int eSalary;

    employee(int empId,String eName,int eSalary){
        this.empId=empId;
        this.eName=eName;
        this.eSalary=eSalary;
    }
}
class Manager extends employee{
    String department;

    Manager(int empId, String eName, int eSalary, String department){
        super(empId,eName,eSalary);
        this.department=department;
    }
    void displayEmployeeDetails(){
        System.out.println("Employee Id: "+ empId);
        System.out.println("Employee name: "+ eName);
        System.out.println("Employee Salary: "+ eSalary);
        System.out.println("Employee Department: "+department);
    }

    public static void main(String[] args) {
        Manager m1 = new Manager(043,"Dalima Negi",8500000,"IT");
        m1.displayEmployeeDetails();
    }
}
