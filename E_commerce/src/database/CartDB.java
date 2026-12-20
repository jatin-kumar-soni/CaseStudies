package database;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import model.ShoppingCart;

public class CartDB {

    public static final Map<String, List<ShoppingCart>> cartDB = new HashMap<>();

    static {

        // Customer 1 - Rahul Sharma
        List<ShoppingCart> cart1 = new ArrayList<>();

        cart1.add(new ShoppingCart("PROD-0001", "iPhone 16 Mobile", 1, 79999.0));
        cart1.add(new ShoppingCart("PROD-0005", "Wireless Mouse", 2, 1598.0));
        cart1.add(new ShoppingCart("PROD-0006", "Wireless Keyboard", 1, 1499.0));

        cartDB.put("CUST-0001", cart1);


        // Customer 2 - Priya Verma
        List<ShoppingCart> cart2 = new ArrayList<>();

        cart2.add(new ShoppingCart("PROD-00011", "Cotton T Shirt", 2, 1398.0));
        cart2.add(new ShoppingCart("PROD-00012", "Blue Denim Jeans", 1, 1999.0));
        cart2.add(new ShoppingCart("PROD-00016", "Running Sports Shoes", 1, 3999.0));

        cartDB.put("CUST-0002", cart2);


        // Customer 3 - Amit Kumar
        List<ShoppingCart> cart3 = new ArrayList<>();

        cart3.add(new ShoppingCart("PROD-0009", "Gaming Laptop", 1, 55999.0));
        cart3.add(new ShoppingCart("PROD-0005", "Wireless Mouse", 1, 799.0));
        cart3.add(new ShoppingCart("PROD-0007", "Bluetooth Headphones", 2, 4998.0));

        cartDB.put("CUST-0003", cart3);


        // Customer 4 - Neha Singh
        List<ShoppingCart> cart4 = new ArrayList<>();

        cart4.add(new ShoppingCart("PROD-00026", "Premium Basmati Rice", 3, 1797.0));
        cart4.add(new ShoppingCart("PROD-00027", "Whole Wheat Flour", 2, 598.0));
        cart4.add(new ShoppingCart("PROD-00030", "Premium White Sugar", 5, 245.0));
        cart4.add(new ShoppingCart("PROD-00028", "Sunflower Cooking Oil", 2, 398.0));

        cartDB.put("CUST-0004", cart4);


        // Customer 5 - Rohit Gupta
        List<ShoppingCart> cart5 = new ArrayList<>();

        cart5.add(new ShoppingCart("PROD-00021", "Double Door Refrigerator", 1, 28999.0));
        cart5.add(new ShoppingCart("PROD-00024", "Electric Mixer Grinder", 1, 3499.0));
        cart5.add(new ShoppingCart("PROD-00025", "Electric Kettle", 2, 2998.0));

        cartDB.put("CUST-0005", cart5);


        // Customer 6 - Sneha Das
        List<ShoppingCart> cart6 = new ArrayList<>();

        cart6.add(new ShoppingCart("PROD-00013", "Denim Jacket", 1, 2999.0));
        cart6.add(new ShoppingCart("PROD-00015", "Sports T Shirt", 3, 2097.0));
        cart6.add(new ShoppingCart("PROD-00020", "Casual Slippers", 2, 998.0));

        cartDB.put("CUST-0006", cart6);


        // Customer 7 - Arjun Mehta
        List<ShoppingCart> cart7 = new ArrayList<>();

        cart7.add(new ShoppingCart("PROD-0002", "MacBook Air M4 Laptop", 1, 99900.0));
        cart7.add(new ShoppingCart("PROD-0005", "Wireless Mouse", 1, 799.0));

        cartDB.put("CUST-0007", cart7);


        // Customer 8 - Pooja Jain
        List<ShoppingCart> cart8 = new ArrayList<>();

        cart8.add(new ShoppingCart("PROD-00026", "Premium Basmati Rice", 2, 1198.0));
        cart8.add(new ShoppingCart("PROD-00030", "Premium White Sugar", 3, 147.0));
        cart8.add(new ShoppingCart("PROD-00028", "Sunflower Cooking Oil", 4, 796.0));

        cartDB.put("CUST-0008", cart8);


        // Customer 9 - Vikas Yadav
        List<ShoppingCart> cart9 = new ArrayList<>();

        cart9.add(new ShoppingCart("PROD-00019", "Leather Formal Shoes", 1, 1999.0));
        cart9.add(new ShoppingCart("PROD-00014", "Cotton Formal Shirt", 2, 2998.0));
        cart9.add(new ShoppingCart("PROD-00012", "Blue Denim Jeans", 2, 3998.0));

        cartDB.put("CUST-0009", cart9);


        // Customer 10 - Anjali Roy (Empty Cart)
        List<ShoppingCart> cart10 = new ArrayList<>();

        cartDB.put("CUST-00010", cart10);
    }
}