package mftplus.model.entity;

import java.util.Scanner;

public class ProductTest {
    public static void main(String[] args) {
        Product product = new Product(
                1,
                "Samsung",
                1.5,
                1000
        );


        System.out.println(product);

        product.sabteMahsol();

        product.afzodanBeSabadeKharid();

    }
}
