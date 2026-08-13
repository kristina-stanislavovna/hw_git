import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        /*Павел, [13 Aug 2026 at 16:16:59]:
Создать метод в репозитории который будет искать самый дорогой продукт


Павел, [13 Aug 2026 at 16:16:59]:
Метод который будет искать общую сумму всех продуктов цен


Павел, [13 Aug 2026 at 16:16:59]:
Метод который посчитает количество продуктов по опрелеленному типа


Павел, [13 Aug 2026 at 16:16:59]:
Метод который найдет продукты в называние которые заканчиваются на словосочетание переданное через аргумент


Павел, [13 Aug 2026 at 16:16:59]:
Метод который надет общую сумму всех продуктов год выпуска которого будет меньше года переданного через аргумент


Павел, [13 Aug 2026 at 16:16:59]:
Все это отправить одним пул реквестом


Павел, [13 Aug 2026 at 16:16:59]:
Все сделать в репозитории с костром работали на прошлом уроке*/
        List<Product> products = List.of(
                new Product(11, "Macbook pro i9", 1000, Type.TECH, LocalDate.of(2025, 10, 2)),
                new Product(12, "Samsung", 700, Type.TECH, LocalDate.now()),
                new Product(13, "Table", 120, Type.HOME, LocalDate.of(2024, 12, 12)),
                new Product(14, "Сhair", 90, Type.HOME, LocalDate.of(2025, 11, 4)),
                new Product(15, "Pizza", 3333, Type.FOOD, LocalDate.now()),
                new Product(16, "KFCPizza", 10, Type.FOOD, LocalDate.now()),
                new Product(17, "Iphon 16 pro", 900, Type.TECH, LocalDate.of(2024, 12, 3))
        );

        ProductRepository productRepository = new ProductRepositoryImpl(products);
        Product maxProduct = productRepository.maxPriceProdutc(products);
        System.out.println(maxProduct);
        int total = productRepository.sum(products);
        System.out.println("Total sum: " + total);
        int countByType = productRepository.countByType(products, Type.TECH);
        System.out.println("Count products: " + countByType + " by type: " + Type.TECH);
        List<Product> ending = productRepository.endWish(products, "zza");
        if (ending.isEmpty()) {
//            System.out.println("Products is not found");
            throw new productNotFind("<<No products found>>");
        } else {
            System.out.println(ending);
        }

        int totalSumbyYear = productRepository.sumProductsByDate(products, 2026);
        System.out.println("Total sum by year: " + totalSumbyYear);

    }
}
