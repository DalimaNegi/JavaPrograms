class A {
    static void display(){
        System.out.println("Display A");
    }
    void message(){
        System.out.println("Message in A");
    }
}
class B extends A{
    static void display(){
        System.out.println("Display B");
    }
    void message(){
        System.out.println("Message in B");
    }

    public static void main(String[] args) {
        A ob1 = new A();
        ob1.display();
        ob1.message();

        B ob2 = new B();
        ob2.display();
        ob2.message();

        A ob3 = new B();
        ob3.display(); //static method is hidden (decided by reference type)
        ob3.message(); //instance method is overridden (decided by object type)
    }
}

