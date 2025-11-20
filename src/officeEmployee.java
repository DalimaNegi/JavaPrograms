class officeEmployee {
    String empName;
    static String companyName;

    officeEmployee(String empName){
        this.empName=empName;
    }

    static{
        companyName = "Meta";
    }
    static void displayCompanyName(){
        System.out.println("Name of company is "+ companyName);
    }
    void displayEmployeeDetails(){
        System.out.println("Employee Name: "+empName);
        System.out.println("Name of company is "+ companyName);
        System.out.println();
    }

    public static void main(String[] args) {
        officeEmployee e1 = new officeEmployee("Dalima Negi");
        officeEmployee e2 = new officeEmployee("Kanishka");
        officeEmployee e3 = new officeEmployee("Vaibhav");

        displayCompanyName();

        e1.displayEmployeeDetails();
        e2.displayEmployeeDetails();
        e3.displayEmployeeDetails();

        System.out.println("\n Changing Company name for all employees");
        officeEmployee.companyName= "Netflix";

        e1.displayEmployeeDetails();
        e2.displayEmployeeDetails();
        e3.displayEmployeeDetails();
    }
}
