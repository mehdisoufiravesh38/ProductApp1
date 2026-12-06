package mftplus.model.entity;

import lombok.*;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@ToString

public class Mobile extends Electrical{
    private int screensize;

    public boolean Call(boolean call){
        if (call == true) {
            System.out.println("Call is connected");
            return true;
        }
        else {
            System.out.println("Call is disconnected");
            return false;
        }
    }
}
