package kitchen.model;

public final class Menu {

    //private constructor so no object can be created
    private Menu() {
    }

    public static int price(String item) throws ItemUnavailableException {
        return switch (item) {
            case "Pizza" -> 300;
            case "Pasta" -> 250;
            case "Soup" -> 150;
            default -> throw new ItemUnavailableException(item);
        };
    }
}
