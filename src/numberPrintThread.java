class myThread extends Thread{
    public void run(){
        for (int i = 1; i < 6; i++) {
            System.out.println(i);
        }
    }
}
class numberPrintThread{
    public static void main(String[] args) {
        myThread t1 = new myThread();
        t1.start();
    }
}
