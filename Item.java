public class Item implements Weighable {
    private String name;
    private double weight;

    
    public Item(String name, double weight) {
        this.name = name;
        this.weight = weight;
    }

    
    @Override
    public double getWeight() {
        return weight;
    }
    
    public void setWeight(double weight) {
		this.weight = weight;
	}


	public void setName(String name) {
		this.name = name;
	}

	public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name + " (" + weight + " kg)";
    }
}