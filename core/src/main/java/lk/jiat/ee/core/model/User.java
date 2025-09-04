package lk.jiat.ee.core.model;

import java.io.Serializable;

public class User implements Serializable {
    Integer userId;
    String fullname;
    String email;
    String password;

    public User() {
    }
    public User(Integer userId, String fullname, String email, String password) {
        this.userId = userId;
        this.fullname = fullname;
        this.email = email;
        this.password = password;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
