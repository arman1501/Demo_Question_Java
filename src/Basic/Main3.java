package Basic;

import java.util.Scanner;

public class Main3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");

        try{

            int age = sc.nextInt();
            System.out.println("Your age is: "+age);

        } catch (Exception e){
            System.out.println("Invalid input, please enter a number!");

        }

        sc.close();
    }

}
