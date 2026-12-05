package mftplus.model.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Setter
@Getter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder

public class Product {
    private int ProductId;
    private String nameProduct;
    private double weightProduct;
    private double priceProduct;

    public void createProduct(Product product){
        if (product == null){
            System.out.println("There aren't any product");
        }
        else{
            System.out.println("There are products");
        }
    }
}
