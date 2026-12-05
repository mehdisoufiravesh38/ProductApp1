package mftplus.model.entity;

public class EmployeeTest {
    public static void main(String[] args) {
        Employee employee = new Employee(
                1,
                "lisans",
                "Developer"
        );
        employee.setNationalCode(123123);
        employee.setFirstName("Mehdi");
        employee.setEmail("mehdisoufiravesh38@gmail.com");
        employee.setLastName("Soufi");
        employee.setPhoneNumber("091220");
        employee.setAddress("Tehran");
        employee.setUserName("Mehdi123");
        employee.setPassword("java123");

        System.out.println(employee);
    }
}
