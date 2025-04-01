package controller;

public class AdminController {
    private static AdminController instance;

    private AdminController(){

    }
    public static AdminController getInstance() {
        if (instance == null)
            instance = new AdminController();
        return instance;
    }

}
