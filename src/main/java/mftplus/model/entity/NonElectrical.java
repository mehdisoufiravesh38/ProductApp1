package mftplus.model.entity;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@ToString
@SuperBuilder
@NoArgsConstructor

public class NonElectrical extends Product{
    private int description;


    public String salemBodan(boolean salamat){
        if (salamat == true){
            return "Salem";
        }
        else {
            return "kharab";
        }
    }
}
