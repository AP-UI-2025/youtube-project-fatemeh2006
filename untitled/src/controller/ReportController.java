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
    public void reportContent(String userName,Long contentId,String explanation){
        for (User x:Database.getInstance().getAllUsers()){
            if(x.getUserName().equals(userName))
            {
                Report newReport=new Report(x,contentId,explanation);
                Database.getInstance().getAllReports().add(newReport);
                for (Content content:Database.getInstance().getAllContents()){
                    if(content.getContentId()==contentId)
                        newReport.setReportedUserId(x.getUserId());

                }
            }
        }
    }
    public void reportUser(String userName,Long contentId,String explanation){

    }
}
