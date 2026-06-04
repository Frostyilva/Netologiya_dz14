import java.util.*;

public class Main {
    public static void main(String[] args) {
        Address firstAddress = new Address("America", "New York");
        Address secondAddress = new Address("France", "Paris");
        Address thirdAddress = new Address("Britain", "London");

        Map<Address, Integer> costPerAddress = new HashMap<>();
        costPerAddress.put(firstAddress, 10);
        costPerAddress.put(secondAddress, 25);
        costPerAddress.put(thirdAddress, 15);
        Scanner scanner = new Scanner(System.in);

        List<Integer> costs = new ArrayList<>();
        Set<String> uniqueCountries = new HashSet<>();


        while (true) {
            System.out.println("Введите заказы или end для выхода. ");
            System.out.println();
            System.out.println("Заполнение нового заказа.");
            System.out.print("Введите страну: ");

            String countryInput = scanner.nextLine();

            if ("end".equals(countryInput)) {
                break;
            }

            System.out.print("Введите город: ");
            String cityInput = scanner.nextLine();

            Address inputAddress = new Address(countryInput, cityInput);

            if (costPerAddress.containsKey(inputAddress)) {
                System.out.print("Введите вес (кг): ");
                int weight = Integer.parseInt(scanner.nextLine());
                int cost = weight * costPerAddress.get(inputAddress);
                costs.add(cost);
                uniqueCountries.add(countryInput);

                System.out.println("Стоимость доставки составляет: " + cost);
                printMessage(costs, uniqueCountries);
            } else {
                System.out.println("Доставки по этому адресу нет");
                printMessage(costs, uniqueCountries);
            }


        }

    }

    public static int getSum(List<Integer> costs) {
        int totalCost = 0;
        for (int cost : costs) {
            totalCost += cost;
        }
        return totalCost;
    }

    public static void printMessage(List<Integer> costs, Set<String> uniqueCountries) {
        System.out.println("Общая стоимость всех доставок: " + getSum(costs));
        System.out.println("Количество уникальных стран для доставки: " + uniqueCountries.size());
        System.out.println();
    }
}