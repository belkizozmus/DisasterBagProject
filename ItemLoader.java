import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ItemLoader {

    
    public static List<Item> loadItems(String fileName) {
        List<Item> items = new ArrayList<>();
        File file = new File(fileName);

        
        if (!file.exists()) {
            System.out.println("Error: " + fileName + " file not found");
            return items;
        }

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                
               
                if (line.trim().isEmpty()) continue;


                String[] parts = line.split(";");

                if (parts.length == 2) {
                    String name = parts[0].trim();
                    try {

                        double weight = Double.parseDouble(parts[1].trim());
                        items.add(new Item(name, weight));
                    } catch (NumberFormatException e) {
                        System.out.println("weight format error" + line);
                    }
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("error, file is not reading" + e.getMessage());
        }

        return items;
    }


    public static void addItemToFile(String fileName, Item item) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            writer.newLine(); 
            writer.write(item.getName() + ";" + item.getWeight());
            System.out.println("item appended to file");
        } catch (IOException e) {
            System.out.println("an error occurred while writing to the file" + e.getMessage());
        }
    }
}