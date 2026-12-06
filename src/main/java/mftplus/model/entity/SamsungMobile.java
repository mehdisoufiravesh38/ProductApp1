package mftplus.model.entity;

import lombok.*;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@ToString

public class SamsungMobile extends Mobile{
    private String model;

    public String playStore(boolean googleAccount){
        if (googleAccount == true){
            return "google account is defined";
        }
        else {
            return "Google account is not defined";
        }
    }
}
