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
    public boolean login(String userName,String password){
        return true;
    }
    public StringBuilder viewPopularChannels(){
        return null;
    }
    public StringBuilder ViewPopularContents(){
        return null;
    }
    public StringBuilder showAllUsers(){
        return null;
    }
    public StringBuilder showAllContents(){
        return null;
    }
    public StringBuilder showAllReports(){
        return null;
    }
    public boolean manageReport(Long reportId,String choose){
        return true;

    }
    public void unblockUser(Long UserId){

    }



}
