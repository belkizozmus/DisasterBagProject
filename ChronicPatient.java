public class ChronicPatient extends Person {

    
    public ChronicPatient(String name) {
        super(name);
    }

    @Override
    public String getPersonalItemsFileName() {
        return "chronic_items.txt"; 
    }

    @Override
    public String toString() {
        return super.getName() + " (Chronic Patent)";
    }
 
}