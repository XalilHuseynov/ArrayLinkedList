package ClassTask1;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> names = new ArrayList<>();
        names.add("John");
        names.add("Wick");
        names.add("Bjorn");
        names.add("Ragnar");
        names.add("Walter");
        System.out.print("Please enter index : ");
        try {
            int index= input.nextInt();
            System.out.println(names.get(index));

        }catch (IndexOutOfBoundsException e){
            System.out.println("Exception handled. Index ouf of range");
        }finally {
            System.out.println("Program continues after check");
        }
        System.out.print("Enter name to add list : ");
        input.nextLine();
        String nameToAdd= input.nextLine();
        names.add(nameToAdd);
        System.out.println("\nAfter changes : ");
        for(String name : names){
            System.out.println(name);
        }

    }
}