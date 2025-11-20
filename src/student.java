public class student {
    String sName;
    int age;

    student(String sName,int age ){
        this.sName=sName;
        this.age=age;
    }
    void displayDetails(){
        System.out.println("Name: "+sName);
        System.out.println("age: "+age);
    }

    public static void main(String[] args) {
        student s = new student("Khushii",21);
        s.displayDetails();
    }
}
