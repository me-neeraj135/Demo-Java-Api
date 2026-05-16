package firstSpringProject.dto;

public class EmployeeDto {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;

    // Fix 1: Explicit empty constructor (Required by Jackson to deserialize JSON)
    public EmployeeDto() {
    }

    // Fix 2: Properly assign the incoming parameters using 'this.'
    public EmployeeDto(Long id, String firstName, String lastName, String email) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    // Fix 3: Added 'this.' so Java knows to update the class variable
    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
