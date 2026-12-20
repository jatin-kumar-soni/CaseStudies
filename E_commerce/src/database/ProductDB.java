package database;

import java.util.*;
import model.Product;

public class ProductDB {

    public static final List<Product> productDB = new ArrayList<>();

    static {

        // Sugar Products
        productDB.add(new Product("White Sugar", "PROD-0001", "Grocery", 49, 100, "Madhur"));
        productDB.add(new Product("Brown Sugar", "PROD-0002", "Grocery", 89, 50, "Organic India"));
        productDB.add(new Product("Organic Sugar", "PROD-0003", "Grocery", 120, 30, "Tata"));
        productDB.add(new Product("Sugar Free Gold", "PROD-0004", "Grocery", 199, 40, "Zydus"));
        productDB.add(new Product("Sugar Powder", "PROD-0005", "Grocery", 65, 60, "Madhur"));
        productDB.add(new Product("Sugar Free Biscuits", "PROD-0006", "Snacks", 50, 80, "Britannia"));

        // Rice Products
        productDB.add(new Product("Basmati Rice", "PROD-0007", "Grocery", 599, 100, "India Gate"));
        productDB.add(new Product("Brown Rice", "PROD-0008", "Grocery", 299, 50, "Daawat"));
        productDB.add(new Product("White Rice", "PROD-0009", "Grocery", 250, 70, "Fortune"));
        productDB.add(new Product("Organic Rice", "PROD-00010", "Grocery", 399, 40, "Organic India"));
        productDB.add(new Product("Rice Flour", "PROD-00011", "Grocery", 89, 60, "Aashirvaad"));

        // Milk Products
        productDB.add(new Product("Full Cream Milk", "PROD-00012", "Dairy", 68, 100, "Amul"));
        productDB.add(new Product("Toned Milk", "PROD-00013", "Dairy", 56, 80, "Mother Dairy"));
        productDB.add(new Product("Milk Powder", "PROD-00014", "Dairy", 299, 30, "Nestle"));
        productDB.add(new Product("Chocolate Milk", "PROD-00015", "Dairy", 45, 50, "Amul"));
        productDB.add(new Product("Almond Milk", "PROD-00016", "Dairy", 199, 20, "Sofit"));
        productDB.add(new Product("Dairy Milk Chocolate", "PROD-00017", "Snacks", 100, 90, "Cadbury"));

        // Oil Products
        productDB.add(new Product("Mustard Oil", "PROD-00018", "Grocery", 169, 70, "Fortune"));
        productDB.add(new Product("Sunflower Oil", "PROD-00019", "Grocery", 149, 60, "Saffola"));
        productDB.add(new Product("Coconut Oil", "PROD-00020", "Grocery", 199, 40, "Parachute"));
        productDB.add(new Product("Olive Oil", "PROD-00021", "Grocery", 499, 25, "Figaro"));
        productDB.add(new Product("Hair Oil", "PROD-00022", "PersonalCare", 120, 50, "Dabur"));

        // Tea Products
        productDB.add(new Product("Green Tea", "PROD-00023", "Beverages", 199, 40, "Lipton"));
        productDB.add(new Product("Black Tea", "PROD-00024", "Beverages", 149, 60, "Tata"));
        productDB.add(new Product("Masala Tea", "PROD-00025", "Beverages", 249, 30, "Red Label"));
        productDB.add(new Product("Lemon Tea", "PROD-00026", "Beverages", 129, 20, "Lipton"));
        productDB.add(new Product("Ginger Tea", "PROD-00027", "Beverages", 179, 0, "Tata"));

        // Laptop Products
        productDB.add(new Product("Gaming Laptop", "PROD-00028", "Electronics", 89999, 10, "Acer"));
        productDB.add(new Product("Business Laptop", "PROD-00029", "Electronics", 65999, 15, "Dell"));
        productDB.add(new Product("Student Laptop", "PROD-00030", "Electronics", 39999, 20, "HP"));
        productDB.add(new Product("Laptop Charger", "PROD-00031", "Electronics", 1999, 30, "HP"));
        productDB.add(new Product("Laptop Bag", "PROD-00032", "Accessories", 999, 50, "Lenovo"));
        productDB.add(new Product("Laptop Stand", "PROD-00033", "Accessories", 1499, 25, "Portronics"));

        // Mobile Products
        productDB.add(new Product("Gaming Mobile", "PROD-00034", "Electronics", 45999, 15, "Samsung"));
        productDB.add(new Product("Mobile Charger", "PROD-00035", "Electronics", 999, 50, "Samsung"));
        productDB.add(new Product("Mobile Cover", "PROD-00036", "Accessories", 299, 100, "Spigen"));
        productDB.add(new Product("Mobile Stand", "PROD-00037", "Accessories", 499, 40, "Portronics"));
        productDB.add(new Product("Mobile Screen Guard", "PROD-00038", "Accessories", 199, 80, "Spigen"));

        // Shoes Products
        productDB.add(new Product("Running Shoes", "PROD-00039", "Footwear", 3999, 30, "Nike"));
        productDB.add(new Product("Sports Shoes", "PROD-00040", "Footwear", 2999, 25, "Adidas"));
        productDB.add(new Product("Formal Shoes", "PROD-00041", "Footwear", 1999, 15, "Bata"));
        productDB.add(new Product("Casual Shoes", "PROD-00042", "Footwear", 2499, 0, "Puma"));
        productDB.add(new Product("Walking Shoes", "PROD-00043", "Footwear", 1999, 40, "Skechers"));

        // Shirt Products
        productDB.add(new Product("Cotton Shirt", "PROD-00044", "Clothing", 999, 50, "Peter England"));
        productDB.add(new Product("Formal Shirt", "PROD-00045", "Clothing", 1499, 40, "Van Heusen"));
        productDB.add(new Product("Casual Shirt", "PROD-00046", "Clothing", 1299, 30, "Levis"));
        productDB.add(new Product("Black T Shirt", "PROD-00047", "Clothing", 699, 80, "Nike"));
        productDB.add(new Product("White T Shirt", "PROD-00048", "Clothing", 699, 60, "Adidas"));

        // Additional Products
        productDB.add(new Product("Wireless Mouse", "PROD-00049", "Electronics", 799, 50, "Logitech"));
        productDB.add(new Product("Wireless Keyboard", "PROD-00050", "Electronics", 1499, 0, "Logitech"));
    }
}