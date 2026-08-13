import java.time.LocalDate;
import java.util.Date;

public class Product {
    private int id;
    private String name;
    private int price;
    private Type type;
    private LocalDate dateIssue;

    public Product(int id, String name, int price, Type type, LocalDate dateIssue) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.type = type;
        this.dateIssue = dateIssue;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public Type getType() {
        return type;
    }

    public LocalDate getDateIssue() {
        return dateIssue;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", type=" + type +
                ", dateIssue=" + dateIssue +
                '}' + '\n';
    }
}
