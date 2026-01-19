public class Baby extends Person {

    
    public Baby(String name) {
        super(name);
    }

    @Override
    public String getPersonalItemsFileName() {
        return "baby_items.txt"; 
    }

    @Override
    public String toString() {
        return super.getName() + "(Baby)";
    }
 
}