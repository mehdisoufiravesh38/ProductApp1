package mftplus.model.entity;

import java.util.TreeMap;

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
