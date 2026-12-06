package mftplus.model.entity;

import lombok.*;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@ToString

public class AppleMobile extends Mobile{
    private String serries;

    public String AppleId(boolean appleId){
        if (appleId == true){
            return "Apple Id install successfully";
        }
        else{
            return "Enter your apple id";
        }
    }
}
