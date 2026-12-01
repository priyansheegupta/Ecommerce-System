
package com.company;

import java.time.LocalDate;
import java.util.Scanner;

import com.company.entity.Customer;
import com.company.entity.Order;
import com.company.entity.Product;

import com.company.service.CustomerService;
import com.company.service.OrderService;
import com.company.service.ProductService;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CustomerService customerService = new CustomerService();
        ProductService productService = new ProductService();
        OrderService orderService = new OrderService();

        Customer customer = null;

        int choice;

        do {

            System.out.println("\n========== E-COMMERCE MANAGEMENT SYSTEM ==========");
            System.out.println("1. Register Customer");
            System.out.println("2. Add Product");
            System.out.println("3. Place Order");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.println("\n----- Customer Registration -----");

                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();

                    customer = new Customer(name, email, phone);

                    customerService.registerCustomer(customer);

                    System.out.println("Customer Registered Successfully!");

                    break;

                case 2:

                    System.out.println("\n----- Add Product -----");

                    System.out.print("Enter Product Name: ");
                    String productName = sc.nextLine();

                    System.out.print("Enter Product Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Product Quantity: ");
                    int quantity = sc.nextInt();

                    sc.nextLine();

                    Product product = new Product(
                        productName, price, quantity
                    );

                    productService.addProduct(product);

                    System.out.println("Product Added Successfully!");

                    break;

                case 3:

                    System.out.println("\n----- Place Order -----");

                    if (customer == null) {

                        System.out.println(
                            "Please Register Customer First!"
                        );

                    } else {

                        Order order = new Order(
                            LocalDate.now(), "Placed"
                        );

                        order.setCustomer(customer);

                        orderService.placeOrder(order);

                        System.out.println(
                            "Order Placed Successfully!"
                        );
                    }

                    break;

                case 4:

                    System.out.println(
                        "Thank You for Using E-Commerce System!"
                    );

                    break;

                default:

                    System.out.println(
                        "Invalid Choice! Please Try Again."
                    );
            }

        } while (choice != 4);

        sc.close();
    }
}

