public class rectangle {
    double length;
    double breadth;
    rectangle(){
        length = 0;
        breadth = 0;
    }
    rectangle(double l, double b){
        length = l;
        breadth = b;
    }
    double area(){
        return length*breadth;
    }

    public static void main(String[] args) {
        rectangle r1 = new rectangle(); //default constructor called automatically upon object creation
        System.out.println("Area of rectangle 1 is "+ r1.area());

        rectangle r2 = new rectangle(21.5,15.6);
        System.out.println("Area of rectangle 2 is "+ r2.area());
    }
}
