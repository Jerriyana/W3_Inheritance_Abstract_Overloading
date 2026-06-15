package w3_inheritance_abstract_overloading;

public abstract class User {
    private String email;
    private String password;
    private boolean status;
    UserType usertype;

    public User(String email, String password, boolean status, UserType usertype) {
        this.email = email;
        this.password = password;
        this.status = status;
        this.usertype = usertype;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public boolean isStatus() {
        return status;
    }

    public UserType getUsertype() {
        return usertype;
    }        
}
