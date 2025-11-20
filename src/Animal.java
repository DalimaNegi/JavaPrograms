abstract class Animal {
    abstract void makeSound();

    void sleep(){
        System.out.println("Some animals sleep in the day");
    }
}
class Dog extends Animal{
    void makeSound() {
        System.out.println("Dog makes Barking Sound");
    }
}
class Cat extends Animal{
    void makeSound() {
        System.out.println("Cat makes Meow Sound");
    }
}
class Cow extends Animal{
    void makeSound() {
        System.out.println("Cow makes Moo Sound");
    }
}
class Test{
    public static void main(String[] args) {
        Dog d = new Dog();
        d.makeSound();
        d.sleep();

        Cat c = new Cat();
        c.makeSound();

        Cow cow = new Cow();
        cow.makeSound();
    }
}
