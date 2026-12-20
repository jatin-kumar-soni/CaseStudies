package database;

import java.util.*;
import model.*;

public class CustomerDB {

    public static final Map<String, Customer> customerDB = new HashMap<>();

    static {

        customerDB.put("CUST-0001", new Customer("Rahul@123", "Rahul Sharma", "CUST-0001", "rahul@example.com", "9000000001", "Ranchi Jharkhand"));

        customerDB.put("CUST-0002", new Customer("Priya@456", "Priya Verma", "CUST-0002", "priya@example.com", "9000000002", "Patna Bihar"));

        customerDB.put("CUST-0003", new Customer("Amit#123", "Amit Kumar", "CUST-0003", "amit@example.com", "9000000003", "Delhi"));

        customerDB.put("CUST-0004", new Customer("Neha@789", "Neha Singh", "CUST-0004", "neha@example.com", "9000000004", "Mumbai Maharashtra"));

        customerDB.put("CUST-0005", new Customer("Rohit@123", "Rohit Gupta", "CUST-0005", "rohit@example.com", "9000000005", "Pune Maharashtra"));

        customerDB.put("CUST-0006", new Customer("Sneha#456", "Sneha Das", "CUST-0006", "sneha@example.com", "9000000006", "Kolkata West Bengal"));

        customerDB.put("CUST-0007", new Customer("Arjun@321", "Arjun Mehta", "CUST-0007", "arjun@example.com", "9000000007", "Ahmedabad Gujarat"));

        customerDB.put("CUST-0008", new Customer("Pooja@456", "Pooja Jain", "CUST-0008", "pooja@example.com", "9000000008", "Jaipur Rajasthan"));

        customerDB.put("CUST-0009", new Customer("Vikas#789", "Vikas Yadav", "CUST-0009", "vikas@example.com", "9000000009", "Lucknow Uttar Pradesh"));

        customerDB.put("CUST-00010", new Customer("Anjali@123", "Anjali Roy", "CUST-00010", "anjali@example.com", "9000000010", "Ranchi Jharkhand"));

        customerDB.put("CUST-00011", new Customer("Karan@456", "Karan Malhotra", "CUST-00011", "karan@example.com", "9000000011", "Chandigarh"));

        customerDB.put("CUST-00012", new Customer("Riya#123", "Riya Kapoor", "CUST-00012", "riya@example.com", "9000000012", "Delhi"));

        customerDB.put("CUST-00013", new Customer("Manish@789", "Manish Soni", "CUST-00013", "manish@example.com", "9000000013", "Ranchi Jharkhand"));

        customerDB.put("CUST-00014", new Customer("Kavita@321", "Kavita Mishra", "CUST-00014", "kavita@example.com", "9000000014", "Bhopal Madhya Pradesh"));

        customerDB.put("CUST-00015", new Customer("Saurav#456", "Saurav Kumar", "CUST-00015", "saurav@example.com", "9000000015", "Dhanbad Jharkhand"));

        customerDB.put("CUST-00016", new Customer("Divya@123", "Divya Nair", "CUST-00016", "divya@example.com", "9000000016", "Kochi Kerala"));

        customerDB.put("CUST-00017", new Customer("Akash@789", "Akash Singh", "CUST-00017", "akash@example.com", "9000000017", "Bengaluru Karnataka"));

        customerDB.put("CUST-00018", new Customer("Meera#321", "Meera Iyer", "CUST-00018", "meera@example.com", "9000000018", "Chennai Tamil Nadu"));

        customerDB.put("CUST-00019", new Customer("Nitin@456", "Nitin Patel", "CUST-00019", "nitin@example.com", "9000000019", "Surat Gujarat"));

        customerDB.put("CUST-00020", new Customer("Simran@123", "Simran Kaur", "CUST-00020", "simran@example.com", "9000000020", "Amritsar Punjab"));

        customerDB.put("CUST-00021", new Customer("Varun#789", "Varun Joshi", "CUST-00021", "varun@example.com", "9000000021", "Pune Maharashtra"));

        customerDB.put("CUST-00022", new Customer("Aditi@456", "Aditi Sharma", "CUST-00022", "aditi@example.com", "9000000022", "Bengaluru Karnataka"));

        customerDB.put("CUST-00023", new Customer("Mohit@123", "Mohit Agarwal", "CUST-00023", "mohit@example.com", "9000000023", "Jaipur Rajasthan"));

        customerDB.put("CUST-00024", new Customer("Shreya#321", "Shreya Bose", "CUST-00024", "shreya@example.com", "9000000024", "Kolkata West Bengal"));

        customerDB.put("CUST-00025", new Customer("Deepak@789", "Deepak Verma", "CUST-00025", "deepak@example.com", "9000000025", "Jamshedpur Jharkhand"));

        customerDB.put("CUST-00026", new Customer("Isha@123", "Isha Saxena", "CUST-00026", "isha@example.com", "9000000026", "Noida Uttar Pradesh"));

        customerDB.put("CUST-00027", new Customer("Rahul#456", "Rahul Sharma", "CUST-00027", "rahul27@example.com", "9000000027", "Hyderabad Telangana"));

        customerDB.put("CUST-00028", new Customer("Tanvi@321", "Tanvi Shah", "CUST-00028", "tanvi@example.com", "9000000028", "Mumbai Maharashtra"));

        customerDB.put("CUST-00029", new Customer("Aman@789", "Aman Kumar", "CUST-00029", "aman@example.com", "9000000029", "Patna Bihar"));

        customerDB.put("CUST-00030", new Customer("Ritika#123", "Ritika Soni", "CUST-00030", "ritika@example.com", "9000000030", "Ranchi Jharkhand"));

    }
}