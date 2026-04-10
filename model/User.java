package model;

public class User {

    private int id;
    private String username;
    private String password;
    private String name;
    private String gender;
    private String address;
    private int age;

    // 🔹 Default Constructor
    public User() {}

    // 🔹 Constructor for Login (simple)
    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // 🔹 Full Constructor (without id)
    public User(String username, String password, String name,
                String gender, String address, int age) {
        this.username = username;
        this.password = password;
        this.name = name;
        this.gender = gender;
        this.address = address;
        this.age = age;
    }

    // 🔹 Full Constructor (with id)
    public User(int id, String username, String password, String name,
                String gender, String address, int age) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.name = name;
        this.gender = gender;
        this.address = address;
        this.age = age;
    }

    // =========================
    // GETTERS AND SETTERS
    // =========================

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
    
    @Override
    public String toString() {
        return name;
    }

}