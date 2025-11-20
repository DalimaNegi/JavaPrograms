class Bank {
    double getRateOfInterest(){
        System.out.println("Different bank have different rates of Interest");
        return 0;
    }
}
class SBI extends Bank{
    @Override
    double getRateOfInterest() {
        return 6.5;
    }
}
class ICICI extends Bank{
    @Override
    double getRateOfInterest() {
        return 9.5;
    }
}
class HDFC extends Bank{
    @Override
    double getRateOfInterest() {
        return 7.0;
    }
}
class methodOverriding{
    public static void main(String[] args) {
        Bank a = new Bank();
        System.out.println(a.getRateOfInterest());

        Bank b;
        b= new SBI();
        System.out.println("Interest rate of SBI is "+b.getRateOfInterest()+"%");

        b= new ICICI();
        System.out.println("Interest rate of ICICI is "+b.getRateOfInterest()+"%");

        b= new HDFC();
        System.out.println("Interest rate of HDFC is "+b.getRateOfInterest()+"%");
    }
}
