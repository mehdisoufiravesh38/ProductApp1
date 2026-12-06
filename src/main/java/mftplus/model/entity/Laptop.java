package mftplus.model.entity;

import lombok.*;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@ToString

public class Laptop extends Electrical{
    private int ram;
    private String cpu;
    private String operationSystem;
    private int hard;
    private double storageHard;

    public void installProgram(String program, int programSize){
        if (programSize < storageHard) {
            System.out.println("Barname nasb shod");
            storageHard = hard-programSize;
        }
        else {
            System.out.println("Not enough storage in hard");
        }
    }
}
