import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println("\n=== SMART EARTHQUAKE EMERGENCY BAG ASSISTANT ===");
            System.out.println("1 - Create New Earthquake Bag");
            System.out.println("2 - Add New Item to Category");
            System.out.println("0 - Exit");
            System.out.print("Your choice: ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number");
                continue;
            }

            switch (choice) {
                case 1:
                    createNewBag();
                    break;
                case 2:
                    addNewItemMenu();
                    break;
                case 0:
                    running = false;
                    System.out.println("exiting");
                    break;
                default:
                    System.out.println("İnvalid choice please try again");
            }
        }
    }


    private static void createNewBag() {

        System.out.print("How many family members are there? ");
        int memberCount = Integer.parseInt(scanner.nextLine());
        
        List<Person> familyMembers = new ArrayList<>();

        for (int i = 0; i < memberCount; i++) {
            System.out.print((i + 1) + ". person's name: ");
            String name = scanner.nextLine();

            System.out.println("Select category: 1-Adult 2-Elderly 3-Baby 4-Chronic patient");
            int catChoice = Integer.parseInt(scanner.nextLine());


            switch (catChoice) {
                case 1: familyMembers.add(new Adult(name)); break;
                case 2: familyMembers.add(new Elderly(name)); break;
                case 3: familyMembers.add(new Baby(name)); break;
                case 4: familyMembers.add(new ChronicPatient(name)); break;
                default:
                    System.out.println("İnvalid cateogary, adult has been added by default");
                    familyMembers.add(new Adult(name));
            }
        }


        System.out.println("Risk level: 1-HIGH 2-MEDIUM 3-LOW");
        int riskChoice = Integer.parseInt(scanner.nextLine());
        RiskLevel riskLevel;
        String baseItemsFile;

        switch (riskChoice) {
            case 1: 
                riskLevel = RiskLevel.HIGH; 
                baseItemsFile = "base_items_high.txt"; 
                break;
            case 2: 
                riskLevel = RiskLevel.MEDIUM; 
                baseItemsFile = "base_items_medium.txt"; 
                break;
            case 3: 
                riskLevel = RiskLevel.LOW; 
                baseItemsFile = "base_items_low.txt"; 
                break;
            default: 
                riskLevel = RiskLevel.MEDIUM;
                baseItemsFile = "base_items_medium.txt";
        }


        System.out.print("Bag capacity(kg): ");
        double capacity = Double.parseDouble(scanner.nextLine());


        EmergencyBag bag = new EmergencyBag(capacity);
        

        List<Item> itemsToLoad = new ArrayList<>();
        itemsToLoad.addAll(ItemLoader.loadItems(baseItemsFile));


        for (Person person : familyMembers) {

            itemsToLoad.addAll(ItemLoader.loadItems(person.getPersonalItemsFileName()));
        }


        for (Item item : itemsToLoad) {
            try {
                bag.addItem(item);
            } catch (OverweightBagException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }


        displaySummary(familyMembers, bag);
    }

    private static void displaySummary(List<Person> familyMembers, EmergencyBag bag) {
        System.out.println("\n==== BAG SUMMARY ====");
        
        System.out.println("Family members:");
        for (Person p : familyMembers) {
            System.out.println("- " + p.toString());
        }

        System.out.println("\nItems in Bag:");
        List<Item> items = bag.getItems();
        for (int i = 0; i < items.size(); i++) {
            System.out.println((i + 1) + ". " + items.get(i).toString());
        }

        System.out.println("\nTotal Weight: " + String.format("%.2f", bag.getCurrentWeight()) + " kg");
        System.out.println("Maximum Capacity: " + String.format("%.2f", bag.getMaxCapacity()) + " kg");
        
        if (bag.isWithinLimit()) {
            System.out.println("Status: Within limit");
        } else {
            System.out.println("Status: OVERWEIGHT");
        }
        
        System.out.println("Press Enter to return to the menu...");
        scanner.nextLine();
    }


    private static void addNewItemMenu() {
        System.out.println("Select category to add item:");
        System.out.println("1- Adult");
        System.out.println("2- Elderly");
        System.out.println("3- Baby");
        System.out.println("4- Chronic patient");
        
        int catChoice = Integer.parseInt(scanner.nextLine());
        String targetFile;

        switch (catChoice) {
            case 1: targetFile = "adult_items.txt"; break;
            case 2: targetFile = "elderly_items.txt"; break;
            case 3: targetFile = "baby_items.txt"; break;
            case 4: targetFile = "chronic_items.txt"; break;
            default: 
                System.out.println("İnvalid choice"); 
                return;
        }

        System.out.print("Item name: ");
        String name = scanner.nextLine();
        
        System.out.print("Weight: ");
        double weight = Double.parseDouble(scanner.nextLine());

        Item newItem = new Item(name, weight);
        ItemLoader.addItemToFile(targetFile, newItem); 
    }
}