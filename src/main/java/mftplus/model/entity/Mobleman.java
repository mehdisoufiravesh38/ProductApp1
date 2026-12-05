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

public class Mobleman extends NonElectrical{
    private int chandNafare;
    private String jenseParche;
    private String modelName;

    public boolean testTedadeNafareMobl(int tedadeNafar){
        if (tedadeNafar == this.chandNafare){
            return true;
        }
        else
            return false;
    }
}
