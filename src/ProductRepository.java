import java.time.LocalDate;
import java.util.List;

public interface ProductRepository {
    Product maxPriceProdutc(List<Product> products);

    int sum(List<Product> products);

    int countByType(List<Product> products, Type type);

    List<Product> endWish(List<Product> products, String ending);

    int sumProductsByDate(List<Product> products, int year);



}
