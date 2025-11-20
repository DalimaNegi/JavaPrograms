class account {
    int accountNumber;
    double accountBalance;

    account(int accountNumber,double accountBalance){
        this.accountNumber=accountNumber;
        this.accountBalance=accountBalance;
    }

    void display(){
        System.out.println("Account Number "+ accountNumber);
        System.out.println("Account balance "+ accountBalance);
    }
}

class savingsAccount extends account{
    final String accountType = "Savings Account";
    savingsAccount(int accountNumber,double accountBalance){
        super(accountNumber,accountBalance);
        System.out.println("Account type: "+accountType);
    }
    void addInterest(){
        accountBalance = accountBalance +(accountBalance*0.05);
        System.out.println("Balance after added Interest is " + accountBalance);
    }
}

class currentAccount extends account{
    final String accountType = "Current Account";
    currentAccount(int accountNumber,double accountBalance){
        super(accountNumber,accountBalance);
        System.out.println("Account type: "+accountType);
    }
    void addInterest(){
        accountBalance = accountBalance +(accountBalance*0.09);
        System.out.println("Balance after added Interest is " + accountBalance);
    }

    void withdrawLimit(){
        System.out.println("Withdraw limit is 11000");
    }
}

class hierarchicalInheritance{
    public static void main(String[] args) {
        savingsAccount s = new savingsAccount(120, 40000);
        s.display();
        s.addInterest();
        System.out.println();
        currentAccount c = new currentAccount(130,130000);
        c.display();
        c.addInterest();
        c.withdrawLimit();
    }
}
