package amazon_lite.com.dto;

import amazon_lite.com.model.Role;

public class SignupRequest {


    private String username;
    private String password;
    private Role role;

    public SignupRequest(){}

    public SignupRequest(String username, String password, Role role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }


    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public Role getRole() {
        return role;
    }
    public void setRole(Role role) {
        this.role = role;
    }


}
