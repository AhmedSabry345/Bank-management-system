package team3;

import java.util.ArrayList;
import java.util.List;

public abstract class Person {
    private static int personCounter = 100;

    private String personId;
    private String firstName;
    private String lastName;
    private String nationalId;
    private String phone;
    private String email;
    private String username;
    private String password;

    private static final List<Person> REGISTERED_USERS = new ArrayList<>();
    private static Person currentUser;

    static {
        REGISTERED_USERS.add(new Customer(
                "Demo", "Customer", "29801011234567",
                "01000000001", "demo.customer@example.com", "demo_user", "Pass1234"
        ));
    }

    protected Person(String firstName, String lastName,
                     String nationalId, String phone, String email,
                     String username, String password) {
        this.personId = "P-" + personCounter;
        setFirstName(firstName);
        setLastName(lastName);
        setNationalId(nationalId);
        setPhone(phone);
        setEmail(email);
        setUsername(username);
        setPassword(password);
        personCounter++; // العداد يزيد هنا بس بعد ما كل البيانات تعدي من الـ Validation بنجاح
    }

    public static Person getCurrentUser() {
        return currentUser;
    }

    public String getPersonId() {
        return personId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        if (isBlank(firstName)) {
            throw new IllegalArgumentException("First name cannot be empty.");
        }
        this.firstName = firstName.trim();
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        if (isBlank(lastName)) {
            throw new IllegalArgumentException("Last name cannot be empty.");
        }
        this.lastName = lastName.trim();
    }

    public String getNationalId() {
        return nationalId;
    }

    public void setNationalId(String nationalId) {
        if (isBlank(nationalId)) {
            throw new IllegalArgumentException("National ID cannot be empty.");
        }
        this.nationalId = nationalId.trim();
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        if (isBlank(phone)) {
            throw new IllegalArgumentException("Phone cannot be empty.");
        }
        this.phone = phone.trim();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (isBlank(email)) {
            throw new IllegalArgumentException("Email cannot be empty.");
        }
        String trimmed = email.trim();
        int atIndex = trimmed.indexOf('@');
        int dotIndex = trimmed.lastIndexOf('.');
        if (atIndex <= 0 || dotIndex <= atIndex + 1 || dotIndex == trimmed.length() - 1) {
            throw new IllegalArgumentException("Invalid email format.");
        }
        this.email = trimmed;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        if (isBlank(username)) {
            throw new IllegalArgumentException("Username cannot be empty.");
        }
        this.username = username.trim();
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        if (isBlank(password)) {
            throw new IllegalArgumentException("Password cannot be empty.");
        }
        this.password = password.trim();
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public boolean changePassword(String oldPassword, String newPassword) {
        if (isBlank(oldPassword) || isBlank(newPassword)) {
            return false;
        }
        if (this.password == null || !this.password.equals(oldPassword)) {
            return false;
        }
        setPassword(newPassword);
        return true;
    }

    public boolean updateProfile(String firstName, String lastName, String email) {
        if (isBlank(firstName) || isBlank(lastName) || isBlank(email)) {
            return false;
        }
        setFirstName(firstName);
        setLastName(lastName);
        setEmail(email);
        return true;
    }

    public boolean signUp() {
        if (!(this instanceof Customer)) {
            return false;
        }
        for (Person p : REGISTERED_USERS) {
            if (p.getUsername().equalsIgnoreCase(this.username)) {
                return false;
            }
        }
        REGISTERED_USERS.add(this);
        return true;
    }

    static boolean registerStaff(Person person) {
        if (person == null) {
            return false;
        }
        for (Person p : REGISTERED_USERS) {
            if (p.getUsername().equalsIgnoreCase(person.getUsername())) {
                return false;
            }
        }
        REGISTERED_USERS.add(person);
        return true;
    }

    public static boolean signIn(String username, String password) {
        if (isBlank(username) || isBlank(password)) {
            return false;
        }
        String cleanUser = username.trim();
        String cleanPass = password.trim();
        for (Person p : REGISTERED_USERS) {
            if (p.getUsername().equals(cleanUser) && p.getPassword().equals(cleanPass)) {
                currentUser = p;
                return true;
            }
        }
        return false;
    }

    public void logOut() {
        if (currentUser == this) {
            currentUser = null;
        }
    }

    private static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}