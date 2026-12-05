package mftplus.model.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@ToString
@AllArgsConstructor

public class Customer  extends Person{
    private int customerId;

    public void buy(){
        System.out.println("Mahsol kharid shod");
    }

    public void afzodaneMahsolBeSabadeKharid(){
        System.out.println("Mahsol be sabade kharid ezafe shod");
    }
    public void pardakhteSabadeKharid(){
        System.out.println("Pardakht be dorosti anjam shod");
    }
    public void kamKardaneMahsolAzSabadeKharid(){
        System.out.println("Mahsol az sabade kharid kam shod");
    }

}
