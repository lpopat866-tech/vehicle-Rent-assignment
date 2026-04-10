package controller;

import utils.Session;

public class CustomerController {
    public String getWelcome() {
        return "Welcome: " + Session.getUser().getUsername();
    }

    public void logout() {
        Session.clear();
    }
}
