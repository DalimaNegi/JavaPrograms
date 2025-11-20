class mythread implements Runnable{
    @Override
    public void run() {
        for (int i = 1; i <6 ; i++) {
            System.out.println("This is the message - "+i);
        }
    }
}
class usingRunnable {
    public static void main(String[] args) {
        mythread t = new mythread(); //create runnable object
        Thread thread = new Thread(t); //pass it to thread
        thread.start();
    }
}
