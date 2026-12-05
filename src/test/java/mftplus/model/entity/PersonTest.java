package mftplus.model.entity;

import java.util.Scanner;

public class PersonTest {
    public static void main(String[] args) {
        Person person = new Person(
                123123,
                "Mehdi",
                "Soufi",
                "Tehran",
                "091220",
                "Mehdisoufiravesh38@gmail.com",
                "Mehdi123",
                "Java123"
        );


        System.out.println(person);

        Scanner input = new Scanner(System.in);
        System.out.println("Enter your username:");
        String userName1 = input.nextLine();
        System.out.println("Enter your password:");
        String password1 = input.nextLine();

        person.login(userName1,password1);
    }
}
