package Basic;

class Download extends Thread{
    private String DownloadingItem;

    Download(String Item){
        DownloadingItem = Item;
    }

    @Override
    public void run(){
        for (int i = 1; i <= 3; i++){
            System.out.println("Downloading item - "+ i);

            try{
                sleep(500);

            } catch(InterruptedException e){
                System.out.println(" - was interrupted!");
            }
        }
        System.out.println(DownloadingItem + " - download completed!");
    }

}


public class Main5 {
    public static void main(String[] args) {

        Download A = new Download("ItemA");
        Download B = new Download("ItemB");

        A.start();
        B.start();

        try{
            A.join();
            B.join();
        } catch(InterruptedException e){
            System.out.println("Both interrupted!");
        }

        System.out.println("It's time for watching!");

    }
}
