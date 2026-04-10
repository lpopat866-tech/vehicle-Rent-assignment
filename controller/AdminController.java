package controller;

import utils.Session;

public class AdminController {
    public String getWelcome() {
        return "Welcome Admin: " + Session.getUser().getUsername();
    }

    public void logout() {
        Session.clear();
    }
}
