interface X {
    default void display(){
        System.out.println("X display");
    }
}
interface Y{
    default void display(){
        System.out.println("Y display");
    }
}
class Z implements X,Y{
    public void display(){
        System.out.println("Implementing multiple inheritance using interfaces");
    }

    public static void main(String[] args) {
        Z ob = new Z();
        ob.display();
    }
}
//When two interfaces provide default methods with the same name and signature,
//the implementing class must override that method to resolve ambiguity.
//This is Java’s way of handling the “diamond problem” with interfaces.
