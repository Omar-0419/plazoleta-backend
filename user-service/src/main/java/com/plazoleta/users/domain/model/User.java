
package com.plazoleta.users.domain.model;

public class User {

    private Long id;
    private String firstName;
    private String lastName;
    private String identityDocument;
    private String phone;
    private String email;
    private Role role;
    private String password;
    private Long restaurantId;

    public User() {
    }

    public User(
            Long id,
            String firstName,
            String lastName,
            String identityDocument,
            String phone,
            String email,
            Role role,
            String password,
            Long restaurantId) {

        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.identityDocument = identityDocument;
        this.phone = phone;
        this.email = email;
        this.role = role;
        this.password = password;
        this.restaurantId = restaurantId;
    }

    public Long getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getIdentityDocument() { return identityDocument; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public Role getRole() { return role; }
    public String getPassword() { return password; }
    public Long getRestaurantId() { return restaurantId; }

    public void setId(Long id) { this.id = id; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setIdentityDocument(String identityDocument) { this.identityDocument = identityDocument; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setEmail(String email) { this.email = email; }
    public void setRole(Role role) { this.role = role; }
    public void setPassword(String password) { this.password = password; }
    public void setRestaurantId(Long restaurantId) { this.restaurantId = restaurantId; }
}
