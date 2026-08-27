package product;

import java.util.Arrays;

public enum ProductCategory {
    DESKTOP_COMPUTER("1", "Desktop Computer"),
    LAPTOP("2", "Laptop"),
    TABLET("3", "Tablet"),
    PRINTER("4", "Printer"),
    GAMING_CONSOLE("5", "Gaming Console");

    private final String key;
    private final String description;

    ProductCategory(String key, String description) {
        this.key = key;
        this.description = description;
    }

    public static ProductCategory findByKey(String categoryChoice) {
        return Arrays.stream(ProductCategory.
                values()).
                filter(p -> p.key.equalsIgnoreCase(categoryChoice)).
                findFirst().orElse(null);
    }

    public String getKey() {
        return key;
    }

    public String getDescription() {
        return description;
    }
}
