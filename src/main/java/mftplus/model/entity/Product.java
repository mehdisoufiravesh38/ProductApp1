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
    protected int ProductId;
    private String nameProduct;
    private double weightProduct;
    private double priceProduct;

    public void sabteMahsol(){
        System.out.println("Mahsol sabt shod.");

    }
    public void afzodanBeSabadeKharid(){
        System.out.println("Mahsol be sabade kharid ezafe shod");
    }
}
