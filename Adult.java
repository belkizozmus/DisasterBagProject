public class Adult extends Person {

    
    public Adult(String name) {
        super(name);
    }

    @Override
    public String getPersonalItemsFileName() {
        return "adult_items.txt"; 
    }

    @Override
    public String toString() {
        return super.getName() + " (Adult)";
    }
 
}