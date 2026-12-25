package View;

import java.util.List;

public class IdGenerator <T> {
    private String currentId;

    public IdGenerator() {
        this.currentId = "X000"; // Valeur par défaut, lorsque le type n'est pas fourni
    }

    public IdGenerator(Class<T> type) {
        String typeName = type.getSimpleName();
        if (typeName.startsWith("Medecin")) {
            this.currentId = "MED-000";
        } else if (typeName.startsWith("Manipulateur")) {
            this.currentId = "MAN-000";
        } else {
            this.currentId = typeName.substring(0, 3).toUpperCase() + "-000";
        }
    }

    public String generateId() {
        int separatorIndex = currentId.indexOf('-');
        int prefixLength = separatorIndex + 1;
        int nextNumber = Integer.parseInt(currentId.substring(prefixLength)) + 1;
        currentId = currentId.substring(0, prefixLength) + String.format("%03d", nextNumber);
        return currentId;
    }

    public String generateId(List<String> existingIds) {
        // Recherche du plus grand numero existant pour le type choisi.
        int separatorIndex = currentId.indexOf('-');
        String prefix = currentId.substring(0, separatorIndex + 1);
        int maxNumber = 0;

        if (existingIds != null) {
            for (String id : existingIds) {
                if (id != null && id.startsWith(prefix)) {
                    try {
                        int number = Integer.parseInt(id.substring(prefix.length()));
                        if (number > maxNumber) {
                            maxNumber = number;
                        }
                    } catch (NumberFormatException ignored) {
                    }
                }
            }
        }

        currentId = prefix + String.format("%03d", maxNumber);
        return generateId();
    }
    
}
