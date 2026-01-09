package Basic;

class Cook extends  Thread{
    private String itemName;
    Cook(String name){
        itemName=name;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(itemName + " Cooking:  " + i);
            try {
                sleep(500L);
            } catch (InterruptedException e) {
                System.out.println("Process interrupted");
            }
        }
        System.out.println(itemName + " Cooking complete");
    }
}

public class Main9 {
    public static void main(String[] args) {
        Cook a = new Cook("A");
        Cook b = new Cook("B");

        a.start();
        b.start();

        try {
            a.join();
            b.join();
        } catch (InterruptedException e) {
            System.out.println("Both are interrupted");
        }
        System.out.println("Serve customers");
    }
}
