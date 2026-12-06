package mftplus.model;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Setter
@Getter
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class Employee extends Person{
    private int employeeId;
    private String grade;
    private String job;

    public void develop(){
        System.out.println("Development is done");
   }
}
