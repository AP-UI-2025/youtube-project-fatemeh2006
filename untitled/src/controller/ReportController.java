package controller;

import model.Database;
import model.Report;
import model.User;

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
        for (User x:Database.getInstance().getAllUsers()){
            if(x.getUserName().equals(userName))
              Database.getInstance().getAllReports().add(new Report(x,contentId,explanation));
        }
    }
    public void reportUser(String userName,Long contentId,String explanation){

    }
}
