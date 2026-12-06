package mftplus.model.entity;

import lombok.*;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@ToString

public class Electrical extends Product {
    private int voltage;

    public boolean onShodan(boolean on){
        if (on == true){
            return true;
        }
        else {
            return false;
        }
    }
    public String salemBodan(){
        if (this.voltage == 110 || this.voltage == 220){
            return "Salem";
        }
        else {
            return "kharab";
        }
    }
    public boolean connectInternet(boolean internet){
        if (internet == true){
            System.out.println("Internet is connected");
            return true;
        }
        else {
            System.out.println("Internet is disconnected");
            return false;
        }
    }
}
