import java.util.Scanner; 
public class shopingcart{ 
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in); 
        System.out.print("What iteam would you like to buy ?: ");
        String iteam=scanner.nextLine(); 
        System.out.print("What is the price for each?: ");
        double price =scanner.nextDouble();
        System.out.print("how many you would like?: ");
        int number =scanner.nextInt(); 
        double total=price*number; 
        System.out.println("You have bought" +" "+number+ " "+iteam +"/s");
        System.out.print("Your total is $" + total);
    
    }
}