package mftplus.model.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@ToString
@AllArgsConstructor

public class Seller  extends Person{
    private int sellerId;
    private int productId;

    public void sell(){
        System.out.println("Sell is done");
    }
    public void createProduct(Product product, int sellerId){
        if (product != null && this. sellerId == sellerId){
            System.out.println("محصول با موفقیت ثبت شد");
        }
        else {
            System.out.println("محصولی وجود ندارد");
        }
    }
}
