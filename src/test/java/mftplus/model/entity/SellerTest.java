package mftplus.model.entity;

import lombok.*;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@ToString

public class SellerTest {
    public static void main(String[] args) {
        Seller seller = new Seller();

        Seller.builder().
                sellerId(135).
                productId(1).
                nationalCode(14151).
                firstName("Ali").
                lastName("Ahmadi").
                address("Mashhad").
                phoneNumber("0910").
                email("Aliahmadi@gmail.com").
                userName("Ali123123").
                password("java123").
                build();

        System.out.println(seller);
    }
}
