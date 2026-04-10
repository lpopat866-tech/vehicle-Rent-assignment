package controller;

import dao.UserDAO;
import model.User;
import utils.Session;

public class LoginController {

    private UserDAO userDAO = new UserDAO();

    public String login(String username, String password) {

        if (username == null || username.isEmpty() ||
            password == null || password.isEmpty()) {
            return "Please fill all fields";
        }

        // ✅ ADMIN LOGIN (hardcoded)
        if (username.equals("admin") && password.equals("admin123")) {
            User admin = new User("admin","admin123","admin","male","",18);
            Session.setUser(admin);
            return "SUCCESS:admin";
        }

        // ✅ USER LOGIN (from DB)
        User user = userDAO.getUserByUsernameAndPassword(username, password);

        if (user != null) {
            Session.setUser(user);
            return "SUCCESS:user";
        }

        return "Invalid username or password";
    }
}