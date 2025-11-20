class workEmployee {
    String eName;
    int eId;

    workEmployee(){
        this("Unknown");
        System.out.println("Default constructor called ");
    }

    workEmployee(String eName){
        this(eName,0);
        System.out.println("Parameterized constructor with one argument called ");
    }

    workEmployee(String eName, int eId){
        this.eName = eName;
        this.eId = eId;
        System.out.println("Parameterized constructor with two argument called ");
    }

    void displayDetails(){
        System.out.println("Employee name: "+ eName);
        System.out.println("Employee ID: "+ eId);
    }

    public static void main(String[] args) {
        workEmployee we1 = new workEmployee();
        we1.displayDetails();

        workEmployee we2 = new workEmployee("Dalima");
        we2.displayDetails();

        workEmployee we3 = new workEmployee("Dalima Negi",20);
        we3.displayDetails();
    }
}
