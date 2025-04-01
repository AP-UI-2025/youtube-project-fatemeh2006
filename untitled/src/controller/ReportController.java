package controller;

import model.Report;

public class ReportController {
    private static ReportController instance;

    private ReportController(){

    }
    public static ReportController getInstance() {
        if (instance == null)
            instance = new ReportController();
        return instance;
    }
    public void reportContent(String userName,Long contentId,String explanation){

    }
    public void reportUser(String userName,Long contentId,String explanation){

    }
}
