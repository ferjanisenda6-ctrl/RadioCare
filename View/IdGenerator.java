package View;

public class IdGenerator <T> {
    private String currentId;

    public IdGenerator() {
        this.currentId = "X000"; // Valeur par défaut, lorsque le type n'est pas fourni
    }

    public IdGenerator(Class<T> type) {
        String typeName = type.getSimpleName();
        this.currentId = typeName.substring(0,3).toUpperCase() + "000";
    }

    public String generateId() {
        int prefixLength = 3;
        int nextNumber = Integer.parseInt(currentId.substring(prefixLength)) + 1;
        currentId = currentId.substring(0, prefixLength) + String.format("%03d", nextNumber);
        return currentId;
    }
    
}
