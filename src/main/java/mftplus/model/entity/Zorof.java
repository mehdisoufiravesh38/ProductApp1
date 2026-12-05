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

public class Zorof extends NonElectrical{
    private int chandTeke;
    private String brandName;

    public boolean sehateTedadeTeke(int teke){
        if ( teke == chandTeke){
            return true;
        }
        else {
            return false;
        }
    }
}
