import java.text.DecimalFormat;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int choice;
        int addon;
        Coffee coffee=null;
        DecimalFormat df = new DecimalFormat("Php###.00");
        Scanner scn = new Scanner(System.in);
        System.out.println("[1] Black Coffee");
        System.out.println("[2] Espresso");
        System.out.println("Choose your coffee:");
        choice = scn.nextInt();
        switch(choice){
            case 1:
                coffee = new BlackCoffee();
                break;
            case 2:
                coffee = new Espresso();
                break;
            default:
                System.out.println("Invalid coffee choice. Please input a valid number.");
                System.exit(0);
        }
        System.out.print("How many addons? ");
        addon = scn.nextInt();
        while(addon>0){
            System.out.println("[1] Sugar");
            System.out.println("[2] Milk");
            System.out.println("[3] Caramel Syrup");
            System.out.println("[4] Whipped Cream");
            System.out.println("[5] None");
            System.out.print("Choose an add-on: ");
            choice = scn.nextInt();
            switch(choice){
                case 1:
                    coffee = new Sugar(coffee);
                    break;
                case 2:
                    coffee = new Milk(coffee);
                    break;
                case 3:
                    coffee= new CaramelSyrup(coffee);
                    break;
                case 4:
                    coffee = new WhippedCream(coffee);
                    break;
                case 5:
                    break;
                default:
                System.out.println("Invalid add-on choice. Please input a valid number.");
                System.exit(0);
            }
            addon--;
        }
       System.out.println("Your Order:");
       System.out.printf("Description: %s%n",coffee.getDescription());
       System.out.printf("Cost: %s%n",df.format(coffee.getCost()));
        scn.close();
    }
}
