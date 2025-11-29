public class ThreadKronometre implements Runnable{
    private Thread thread;
    private String threadName;

    public void setThreadName(String threadName)
    {
        this.threadName = threadName;
    }

    public void run()
    {
        System.out.println("Çalışıyor : " + threadName);
        for(int i = 1;i<=10;i++) {
            System.out.println("Kronometre :" + i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException a)
            {
                System.out.println("Kesinti :" + threadName);
            }
        }
    }

    public void start()
    {
        System.out.println("Thread nesnesi oluşturuluyor");
        if(thread==null)
        {
            thread = new Thread(this,threadName);
            thread.start();
        }
    }
}
