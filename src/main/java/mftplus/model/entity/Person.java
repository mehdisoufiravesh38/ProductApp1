package mftplus.model.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@ToString
@AllArgsConstructor


public class Person {
    private int nationalCode;
    private String firstName;
    private String lastName;
    private String address;
    private String phoneNumber;
    private String email;
    private String userName;

    @ToString.Exclude
    private String password;

    public void login(String userName, String password){
        if (this.userName.equalsIgnoreCase(userName) && this.password.equals(password)){
            System.out.println("Login is successfully");
        }
        else {
            System.out.println("User name or password is incorrect");
        }
    }
}
