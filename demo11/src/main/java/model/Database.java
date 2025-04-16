package model;

import java.util.ArrayList;

public class Database {
    private ArrayList<User>allUsers=new ArrayList<>();
    private ArrayList<Content>allContents=new ArrayList<>();
    private ArrayList<Report>allReports=new ArrayList<>();

    private static Database instance;
    private Database(){

    }
    public static Database getInstance(){
        if(instance==null)
            instance=new Database();
        return instance;

    }

    public ArrayList<User> getAllUsers() {
        return allUsers;
    }

    public void setAllUsers(ArrayList<User> allUsers) {
        this.allUsers = allUsers;
    }

    public ArrayList<Content> getAllContents() {
        return allContents;
    }

    public void setAllContents(ArrayList<Content> allContents) {
        this.allContents = allContents;
    }

    public ArrayList<Report> getAllReports() {
        return allReports;
    }

    public void setAllReports(ArrayList<Report> allReports) {
        this.allReports = allReports;
    }
}
