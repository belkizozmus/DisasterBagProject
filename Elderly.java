public class Elderly extends Person {

    
    public Elderly(String name) {
        super(name);
    }

    @Override
    public String getPersonalItemsFileName() {
        return "elderly_items.txt"; 
    }

    @Override
    public String toString() {
        return super.getName() + " (Elderly)";
    }
 
}