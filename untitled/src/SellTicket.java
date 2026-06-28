public class SellTicket extends Thread {
    public static int iCount = 100;

    public void run() {
        while (true) {
            {
                if (iCount <= 0)
                    break;
                System.out.println(Thread.currentThread().getName() + " sell " + iCount);
                iCount--;
            }
        }
    }

    public static void main(String[] args) {
        SellTicket st1 = new SellTicket();
        SellTicket st2 = new SellTicket();
        SellTicket st3 = new SellTicket();
        SellTicket st4 = new SellTicket();

        new Thread(st1).start();
        new Thread(st1).start();
        new Thread(st1).start();
        new Thread(st1).start();

    }
}