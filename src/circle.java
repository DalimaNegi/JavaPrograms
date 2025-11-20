class circle {
    final double pi = 3.14159;
    int radius;
    circle(int radius){
        this.radius=radius;
    }
     void area(){
         double area = pi*radius*radius;
         System.out.println("Area of circle with radius "+radius+" is "+area);

     }
}
class prac33{
    public static void main(String[] args) {
        circle c1 = new circle(9);
        c1.area();
        //c1.pi=5.9;
    }
}
