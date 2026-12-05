package mftplus.model.entity;

public class CustomerTest {
    public static void main(String[] args) {
        Customer customer = new Customer(
                156
        );
        customer.setNationalCode(123123);
        customer.setFirstName("Mehdi");
        customer.setEmail("mehdisoufiravesh38@gmail.com");
        customer.setLastName("Soufi");
        customer.setPhoneNumber("091220");
        customer.setAddress("Tehran");
        customer.setUserName("Mehdi123");
        customer.setPassword("java123");

        System.out.println(customer);
        customer.buy();
        customer.afzodaneMahsolBeSabadeKharid();
        customer.pardakhteSabadeKharid();
        customer.kamKardaneMahsolAzSabadeKharid();
    }
}
