import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {



    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);


        System.out.println("WELCOME TO JOHN'S RESTAURANT!");
        System.out.print("Enter your Name: ");
        String name = s.nextLine();

        System.out.print("Enter your Mobile Number: ");
        int number = s.nextInt();
        s.nextLine();

        CustomerInformation customer = new CustomerInformation(name, number);

        List<MainItems> items = new ArrayList<>();
        String choice;
        do {
            System.out.print("Enter Meal: ");
            String product = s.nextLine();

            System.out.print("Enter Price: ");
            int price = Integer.parseInt(s.nextLine());

            items.add(new MainItems(product, price));

            System.out.print("Add another item? (Yes/No): ");
            choice = s.nextLine().trim();
        } while (choice.equalsIgnoreCase("Yes"));

        s.close();


        try (FileWriter writer = new FileWriter("C:\\Users\\john kharl\\IdeaProjects\\test\\bill.txt")) {
            writer.write("===== JOHN'S RESTAURANT =====\n");
            writer.write("Customer Name: " + customer.name + "\n");
            writer.write("Mobile NO: " + customer.number + "\n");
            writer.write("-----------------------------\n");

            int total = 0;
            for (MainItems item : items) {
                writer.write(item.product + " - " + item.price + "\n");
                total += item.price;
            }

            writer.write("-----------------------------\n");
            writer.write("TOTAL: " + total + "\n");
            writer.write("=============================\n");

            System.out.println("Receipt generated successfully!");
        } catch (IOException e) {
            System.out.println("Unexpected error occurred");
            e.printStackTrace();
        }
    }
}

class CustomerInformation {
    String name;
    int number;

    public CustomerInformation(String na, int nu) {
        this.name = na;
        this.number = nu;
    }
}

class MainItems {
    String product;
    int price;

    public MainItems(String pd, int p) {
        this.product = pd;
        this.price = p;
    }
}