import java.util.ArrayList;
import java.util.List;

public class EmergencyBag {
    private double maxCapacity;     
    private double currentWeight;   
    private List<Item> items;       


    public EmergencyBag(double maxCapacity) {
        this.maxCapacity = maxCapacity;
        this.currentWeight = 0.0;
        this.items = new ArrayList<>();
    }

 
    public void addItem(Item item) throws OverweightBagException {
        double newWeight = currentWeight + item.getWeight();

  
        if (newWeight > maxCapacity) {
            throw new OverweightBagException("Capacity reached !" + item.getName() + "weight: " + item.getWeight() + "kg");
        }

        items.add(item);
        currentWeight = newWeight;
    }
    
    public List<Item> getItems() {
        return items;
    }

    public double getCurrentWeight() {
        return currentWeight;
    }

    public double getMaxCapacity() {
        return maxCapacity;
    }
    
    public boolean isWithinLimit() {
        return currentWeight <= maxCapacity;
    }
}