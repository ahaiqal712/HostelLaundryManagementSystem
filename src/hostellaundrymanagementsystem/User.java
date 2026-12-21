/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hostellaundrymanagementsystem;

/**
 *
 * CB25074 NURUL ASYIKIN BINTI AHMAD SUFIAN
 */
public abstract class User {
    

    // Private attributes (Encapsulation)
    private String fullName;
    private String userId;
    private String userPhoneNum;
    private String userPassword;
    private boolean isRegistered;

    // Constructor
    public User(String fullName, String userId, String userPhoneNum, String password) {
        this.fullName = fullName;
        this.userId = userId;
        this.userPhoneNum = userPhoneNum;
        this.userPassword = password;
        this.isRegistered = false;
    }

    // Register user
    public boolean register() {

        if (fullName != null && !fullName.trim().isEmpty()
                && userId != null && !userId.trim().isEmpty()
                && userPhoneNum != null && !userPhoneNum.trim().isEmpty()
                && userPassword != null && !userPassword.trim().isEmpty()) {

            isRegistered = true;
            System.out.println("Account registered successfully for " + fullName + ".");
            return true;
        }

        System.out.println("Registration failed. Please complete all required information.");
        return false;
    }

    // Login user
    public boolean login(String inputId, String inputPassword) {

        if (!isRegistered) {
            System.out.println("Please register your account first.");
            return false;
        }

        if (userId.equals(inputId) && userPassword.equals(inputPassword)) {
            System.out.println("Login successful! Welcome, " + fullName + ".");
            return true;
        }

        System.out.println("Invalid credentials.");
        return false;
    }

    // No-argument login method
    public boolean login() {
        return isRegistered;
    }

    // Display user details
    public String getUserDetails() {
        return "User ID: " + userId
                + " | Name: " + fullName
                + " | Phone: " + userPhoneNum;
    }

    // Getters and Setters

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserPhoneNum() {
        return userPhoneNum;
    }

    public void setUserPhoneNum(String userPhoneNum) {
        this.userPhoneNum = userPhoneNum;
    }

    public String getUserPassword() {
        return userPassword;
    }

    public void setUserPassword(String userPassword) {
        this.userPassword = userPassword;
    }

    public boolean isIsRegistered() {
        return isRegistered;
    }

    public void setIsRegistered(boolean isRegistered) {
        this.isRegistered = isRegistered;
    }
    
    
}


