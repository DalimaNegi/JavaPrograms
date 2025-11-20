public class shapeVolume {
    int side;
    int radius;
    int height;
    double length;
    double breadth;
    double heightt;

    int volume(int side){
        return side*side*side;
    }
    double volume(int radius,int height){
        return 3.14*radius*radius*height;
    }

    double volume(double length, double breadth, double heightt){
        return length*breadth*heightt;
    }

    public static void main(String[] args) {
        shapeVolume s = new shapeVolume();
        System.out.println("Volume of cylinder is "+s.volume(10,50));
        System.out.println("Volume of cube = "+ s.volume(15));
        System.out.println("Volume of cuboid = "+ s.volume(20,15.7,12.3));
    }
}
