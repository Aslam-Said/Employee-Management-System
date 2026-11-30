package model.Core;

import java.util.Objects;

public class Account {

    private String username;
    private String password;
    private boolean loggedIn;

    public Account(String username, String password) {
        this.username = username;
        this.password = password;
        this.loggedIn = false;
    }

    public Account() { };

    public String getUsername() {
        return username;
    }

    public String getPassword(){return password;}

    public boolean getLoggedIn() {
        return loggedIn;
    }

    public void logIn() {
        loggedIn = true;
    }

    public void logout() {
        loggedIn = false;
    }

    public boolean equals(Object acc) {
        if (this == acc)
            return true;
        if (!(acc instanceof Account other))
            return false;
        return Objects.equals(username, other.username)
                && Objects.equals(password, other.password);
    }

    public int hashCode() {
        return Objects.hash(username, password);
    }
}