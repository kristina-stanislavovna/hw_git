import java.util.ArrayList;
import java.util.List;

public class ProductRepositoryImpl implements  ProductRepository{
    private List<Product> products;

    public ProductRepositoryImpl(List<Product> products) {
        this.products = products;
    }

    public List<Product> getProducts() {
        return products;
    }

    @Override
    public Product maxPriceProdutc(List<Product> products) {
        Product maxProduct = products.get(0);
        for (Product product : products) {
            if (product.getPrice() > maxProduct.getPrice()) {
                maxProduct = product;
            }
        }
        return maxProduct;
    }

    @Override
    public int sum(List<Product> products) {
        return products.stream()
                .mapToInt(Product::getPrice)
                .sum();
    }

//    @Override
//    public int sum(List<Product> products) {
//        int total = 0;
//        for (Product product : products) {
//            total += product.getPrice();
//        }
//        return total;
//    }


    @Override
    public int countByType(List<Product> products, Type type) {
        int count = 0;
        for (Product product : products) {
            if (product.getType() == type) {
                count++;
            }
        }
        return count;
    }

    @Override
    public List<Product> endWish(List<Product> products, String ending) {
        List<Product> x = new ArrayList<>();
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getName().endsWith(ending)) {
                x.add(products.get(i));
            }
        }
        return x;
    }

    @Override
    public int sumProductsByDate(List<Product> products, int year) {
        int sum = 0;
        int finalYear = year - 1;
        for (Product product : products) {
            if (product.getDateIssue().getYear() == finalYear) {
                sum += product.getPrice();
            }
        }
        return sum;
    }
}
