package Person;

public abstract class Person {
    private String personId;
    private String firstName;
    private String lastName;
    private String nationalId;
    private String phone;
    private String email;
    private String username;
    private String password;

    public Person(String personId, String firstName, String lastName, String nationalId,
                  String phone, String email, String username, String password) {
        setPersonId(personId);
        setFirstName(firstName);
        setLastName(lastName);
        setNationalId(nationalId);
        setPhone(phone);
        setEmail(email);
        setUsername(username);
        setPassword(password);
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public boolean changePassword(String oldPassword, String newPassword) {
        if (!password.equals(oldPassword)) {
            System.out.println("Old password is wrong.");
            return false;
        }
        if (isEmpty(newPassword)) {
            System.out.println("New password is empty.");
            return false;
        }
        password = newPassword;
        System.out.println("Password changed.");
        return true;
    }

    public boolean updateProfile(String firstName, String lastName, String phone) {
        if (isEmpty(firstName) || isEmpty(lastName) || isEmpty(phone)) {
            System.out.println("Data cannot be empty.");
            return false;
        }
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        System.out.println("Profile updated.");
        return true;
    }

    // checks if a text is empty
    private boolean isEmpty(String text) {
        return text == null || text.trim().isEmpty();
    }

    // Getters and Setters (a setter only saves the value if it is valid)
    public String getPersonId() { return personId; }
    public void setPersonId(String personId) {
        if (isEmpty(personId)) {
            System.out.println("Person id is empty.");
        } else {
            this.personId = personId;
        }
    }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) {
        if (isEmpty(firstName)) {
            System.out.println("First name is empty.");
        } else {
            this.firstName = firstName;
        }
    }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) {
        if (isEmpty(lastName)) {
            System.out.println("Last name is empty.");
        } else {
            this.lastName = lastName;
        }
    }

    public String getNationalId() { return nationalId; }
    public void setNationalId(String nationalId) {
        if (isEmpty(nationalId)) {
            System.out.println("National id is empty.");
        } else {
            this.nationalId = nationalId;
        }
    }

    public String getPhone() { return phone; }
    public void setPhone(String phone) {
        if (isEmpty(phone)) {
            System.out.println("Phone is empty.");
        } else {
            this.phone = phone;
        }
    }

    public String getEmail() { return email; }
    public void setEmail(String email) {
        if (isEmpty(email) || !email.contains("@")) {
            System.out.println("Email must contain @.");
        } else {
            this.email = email;
        }
    }

    public String getUsername() { return username; }
    public void setUsername(String username) {
        if (isEmpty(username)) {
            System.out.println("Username is empty.");
        } else {
            this.username = username;
        }
    }

    public String getPassword() { return password; }
    public void setPassword(String password) {
        if (isEmpty(password)) {
            System.out.println("Password is empty.");
        } else {
            this.password = password;
        }
    }
}
