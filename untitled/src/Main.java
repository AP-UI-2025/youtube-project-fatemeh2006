import model.Admin;
import view.MainPanel;

import java.text.ParseException;
import java.util.Calendar;
import java.util.Date;

public class Main {
    public static void main(String[] args) {
        Admin.getInstance();
        System.out.println("Hello! Welcome to This Project!");
        try {
            MainPanel.start();
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }

    }
}