class evenNum extends Thread{
    public void run(){
        for (int i = 0; i < 21; i+=2) {
            System.out.println("even- "+i);
        }
    }
}
class oddNum extends Thread{
    public void run(){
        for (int i = 1; i < 21; i+=2) {
            System.out.println("odd- "+i);
        }
    }
}
public class evenOddThread46 {
    public static void main(String[] args) {
        evenNum e = new evenNum();
        oddNum o = new oddNum();
        e.start();
        o.start();
    }
}
