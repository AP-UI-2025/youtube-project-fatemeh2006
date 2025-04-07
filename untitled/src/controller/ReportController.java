package controller;

import model.Content;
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
    public void reportContent(String userName,Long contentId,String explanation,Long reportedUserId){
        for (User user:Database.getInstance().getAllUsers()){
            if(user.getUserName().equals(userName))
            {
                Report newReport=new Report(user,contentId,explanation);
                Database.getInstance().getAllReports().add(newReport);
                for (User user1:Database.getInstance().getAllUsers()){
                    if(user1.getUserId().equals(reportedUserId))
                        newReport.setReportedUserId(user1.getUserId());
                }
            }
        }
    }
    public void reportUser(String userName,Long contentId,String explanation){

    }
}
