import java.util.*;

/**
 * Лабораторна робота №5. Ієрархія квітів, збірка букету, визначення вартості,
 * сортування квітів у букеті за свіжістю
 */
abstract class Flower {
    private String name;
    private String color;
    private double price;
    private int freshness;  // днів з моменту зрізання
    private int stemLength;   // довжина стовбура

    public Flower(String name, String color, double price, int freshness, int stemLength) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Квітка повинна мати назву");
        }
        if (color == null || color.isEmpty()) {
            throw new IllegalArgumentException("Квітка повинна мати колір");
        }
        if (price < 0 || freshness < 0 || stemLength <= 0) {
            throw new IllegalArgumentException("Неправильні параметри");
        }
        this.name = name;
        this.color = color;
        this.price = price;
        this.freshness = freshness;
        this.stemLength = stemLength;
    }

    public String getName() { return name; }
    public String getColor() { return color; }
    public double getPrice() { return price; }
    public int getFreshness() { return freshness; }
    public int getStemLength() { return stemLength; }

    @Override
    public String toString() {
        return name + " (" + color + ", Ціна: " + price + ", Свіжість: " + freshness
                + " день(дні), Довжина стовбура: " + stemLength + " см)";
    }
}

// Класи-нащадки
class Rose extends Flower {
    public Rose(String color, double price, int freshness, int stemLength) {
        super("Троянда", color, price, freshness, stemLength);
    }
}
class Tulip extends Flower {
    public Tulip(String color, double price, int freshness, int stemLength) {
        super("Тюльпан", color, price, freshness, stemLength);
    }
}

/** Клас аксесуари */
class Accessory {
    private String type;
    private double price;

    public Accessory(String type, double price) {
        if (type == null || type.isEmpty()) {
            throw new IllegalArgumentException("Аксесуар повинен мати тип");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Ціна аксесуару не може бути менше 0");
        }
        this.type = type;
        this.price = price;
    }

    public String getType() { return type; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return type + " (Ціна: " + price + ")";
    }
}

/** Клас букет */
class Bouquet {
    private final List<Flower> flowers = new ArrayList<>();
    private final List<Accessory> accessories = new ArrayList<>();

    public void addFlower(Flower flower) {
        if (flower == null) throw new NullPointerException("Квітка не може бути порожньою");
        flowers.add(flower);
    }

    public void addAccessory(Accessory accessory) {
        if (accessory == null) throw new NullPointerException("Аксесуар не може бути порожнім");
        accessories.add(accessory);
    }

    // Підрахунок ціни букету
    public double calculatePrice() {
        double total = 0;
        for (Flower f : flowers) total += f.getPrice();
        for (Accessory a : accessories) total += a.getPrice();
        return total;
    }

    // Сортування за свіжістю
    public void sortByFreshness() {
        flowers.sort(Comparator.comparingInt(Flower::getFreshness));
    }

    //Пошук за довжиною стовбура
    public List<Flower> findByStemLength(int min, int max) {
        List<Flower> result = new ArrayList<>();
        for (Flower f : flowers) {
            if (f.getStemLength() >= min && f.getStemLength() <= max) {
                result.add(f);
            }
        }
        return result;
    }


    @Override
    public String toString() {
        return "Букет:\nКвіти: " + flowers + "\nАксесуари: " + accessories
                + "\nЦіна: " + calculatePrice();
    }
}

/** Головний клас */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Список доступних квітів
        List<Flower> availableFlowers = Arrays.asList(
                new Rose("Біла", 50, 2, 40),
                new Rose("Кремова", 55, 1, 38),
                new Rose("Коралова", 52, 3, 42),
                new Tulip("Жовтий", 30, 1, 25),
                new Tulip("Червоний", 32, 2, 27)
        );

        // Список доступних аксесуарів
        List<Accessory> availableAccessories = Arrays.asList(
                new Accessory("Стрічка", 10),
                new Accessory("Листівка", 5),
                new Accessory("Упаковка", 15)
        );

        Bouquet bouquet = new Bouquet();
        boolean shopOpen = true;

        System.out.println("Квітковий магазин");

        while (shopOpen) {
            try {
                System.out.println("\nОберіть послугу:");
                System.out.println("1 - Додати квіти у букет");
                System.out.println("2 - Додати аксесуар до букету");
                System.out.println("3 - Показати зібраний букет");
                System.out.println("4 - Відсортувати квітки за свіжістю");
                System.out.println("5 - Знайти квітку за довжиною стовбура");
                System.out.println("0 - Вихід");

                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:

                        // Додавання квітки у букет
                        System.out.println("Доступні квіти:");
                        for (int i = 0; i < availableFlowers.size(); i++) {
                            System.out.println((i + 1) + " - " + availableFlowers.get(i));
                        }
                        System.out.print("Вкажіть номер квітки: ");
                        int fIndex = scanner.nextInt() - 1;
                        if (fIndex < 0 || fIndex >= availableFlowers.size()) {
                            System.out.println("Не правильно вказано номер");
                            break;
                        }
                        System.out.print("Оберіть кількість квітів: ");
                        int fAmount = scanner.nextInt();
                        if (fAmount <= 0) {
                            System.out.println("Не правильно вказано кількість квітів");
                            break;
                        }
                        for (int i = 0; i < fAmount; i++) {
                            bouquet.addFlower(availableFlowers.get(fIndex));
                        }
                        System.out.println(fAmount + " " + availableFlowers.get(fIndex).getName() + " (" +
                                availableFlowers.get(fIndex).getColor() + ") додана.");
                        break;

                    case 2:

                        // Додавання аксесуару у букет
                        System.out.println("Доступні аксесуари:");
                        for (int i = 0; i < availableAccessories.size(); i++) {
                            System.out.println((i + 1) + " - " + availableAccessories.get(i));
                        }
                        System.out.print("Вкажіть номер аксесуару: ");
                        int aIndex = scanner.nextInt() - 1;
                        if (aIndex < 0 || aIndex >= availableAccessories.size()) {
                            System.out.println("Вибір некоректний");
                            break;
                        }
                        System.out.print("Вкажіть кількість: ");
                        int amount = scanner.nextInt();
                        if (amount <= 0) {
                            System.out.println("Кількість повинна бути додатним числом");
                            break;
                        }
                        for (int i = 0; i < amount; i++) {
                            bouquet.addAccessory(availableAccessories.get(aIndex));
                        }
                        System.out.println(amount + " " + availableAccessories.get(aIndex).getType() + "(-и) додані");
                        break;

                    case 3:

                        // Показ зібраного букету
                        System.out.println(bouquet);
                        break;

                    case 4:

                        // Сортування квіток у букеті за свіжістю
                        bouquet.sortByFreshness();
                        System.out.println("Квітки відсортовані за свіжістю");
                        System.out.println(bouquet);
                        break;

                    case 5:

                        // Пошук квітки за довжиною стовбура
                        System.out.print("Вкажіть мінімальну довжину стовбура: ");
                        int min = scanner.nextInt();
                        System.out.print("Вкажіть максимальну довжину стовбура: ");
                        int max = scanner.nextInt();
                        if (min > max || min <= 0) {
                            System.out.println("Не правильно вказано діапазон");
                            break;
                        }
                        List<Flower> foundFlowers = bouquet.findByStemLength(min, max);
                        if (!foundFlowers.isEmpty()) {
                            System.out.println("Квітки у діапазоні " + min + "-" + max + " см:");
                            for (Flower f : foundFlowers) {
                                System.out.println(" - " + f);
                            }
                        } else {
                            System.out.println("Квітки не знайдено");
                        }
                        break;


                    case 0:
                        shopOpen = false;
                        System.out.println("До побачення!");
                        break;

                    default:
                        System.out.println("Вибір некоректний");
                }
            } catch (InputMismatchException e) {
                System.err.println("Invalid input. Please enter correct values.");
                scanner.nextLine();
            } catch (IllegalArgumentException | NullPointerException e) {
                System.err.println("Error: " + e.getMessage());
            }
        }

        scanner.close();
    }
}