package Basic;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Performer{
     void perform(){
         System.out.println("This is performer");
     }
}

class Singer extends Performer{

    @Override
    public void perform() {
        System.out.println("This is singer");
    }
}

class Dancer extends Performer{

    @Override
    public void perform() {
        System.out.println("This is dancer");
    }
}

class Magician extends Performer{

    @Override
    public void perform() {
        System.out.println("This is magician");
    }
}



public class Main6 {

    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        System.out.print("How many performer do you add: ");
        int n = sc.nextInt();

        List<Performer> performers = new ArrayList<>();

        while (n-- != 0){
            System.out.print("Press 1 to add singer:\nPress 2 to add dancer:\nPress 3 to add magician:");
            int type = sc.nextInt();

            if(type==1){
                performers.add(new Singer());
            }
            else if(type == 2){
                performers.add(new Dancer());
            }
            else {
                performers.add(new Magician());
            }

        }

        for (Performer pr : performers) {
            pr.perform();
        }

        sc.close();



    }

}
