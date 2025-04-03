package controller;

import java.time.Duration;
import java.util.regex.*;
import java.util.Date;
import model.*;

abstract public class UserController {
    private static int registeredUsers;

    public static boolean canRegister(String newUserName){
        for (int i = 0; i < Database.getInstance().getAllUsers().size(); i++) {
             if(Database.getInstance().getAllUsers().get(i).getUserName().equals(newUserName))
                 return false;
        }
        return true;
    }
    public static boolean acceptableEmail(String email){
        Pattern emailPattern=Pattern.compile("@gmail.com");
        Matcher emailMatcher=emailPattern.matcher(email);
        return emailMatcher.find();
        //الگو میتواند بهتر باشد

    }
    public static boolean acceptablePhoneNumber(String phoneNumber){
        Pattern phoneNumberPattern=Pattern.compile("^(\\+98|0)9\\d{9}$");
        Matcher matcher=phoneNumberPattern.matcher(phoneNumber);
        return matcher.matches();
    }
    public static Long registration(String userName,String password,String firstName,String lastName,String email,String phoneNumber,String profileCover){
        Database.getInstance().getAllUsers().add(new NormalUser(userName,password,firstName,lastName,email,phoneNumber,profileCover));
        registeredUsers++;
        Database.getInstance().getAllUsers().get(registeredUsers-1).getUserPlaylists().add(new Playlist("Liked"));
        Database.getInstance().getAllUsers().get(registeredUsers-1).getUserPlaylists().add(new Playlist("Watch Later"));
        return Database.getInstance().getAllUsers().get(registeredUsers-1).getUserId();
    }
    public static void chooseCategory(Long userid,Category firstCategory){
        for (int i = 0; i < Database.getInstance().getAllUsers().size(); i++) {
            if(Database.getInstance().getAllUsers().get(i).getUserId().equals(userid)){
                Database.getInstance().getAllUsers().get(i).getFavoriteCategory().add(firstCategory);
                break;
            }

        }
    }
    public static void chooseCategory(Long userid,Category firstCategory,Category secondCategory){
        for (int i = 0; i < Database.getInstance().getAllUsers().size(); i++) {
            if(Database.getInstance().getAllUsers().get(i).getUserId().equals(userid)){
                Database.getInstance().getAllUsers().get(i).getFavoriteCategory().add(firstCategory);
                Database.getInstance().getAllUsers().get(i).getFavoriteCategory().add(secondCategory);
                break;
            }

        }
    }
    public static void chooseCategory(Long userid,Category firstCategory,Category secondCategory,Category thirdCategory){
        for (int i = 0; i < Database.getInstance().getAllUsers().size(); i++) {
            if(Database.getInstance().getAllUsers().get(i).getUserId().equals(userid)){
                Database.getInstance().getAllUsers().get(i).getFavoriteCategory().add(firstCategory);
                Database.getInstance().getAllUsers().get(i).getFavoriteCategory().add(secondCategory);
                Database.getInstance().getAllUsers().get(i).getFavoriteCategory().add(thirdCategory);
                break;
            }

        }
    }
    public static void chooseCategory(Long userid,Category firstCategory,Category secondCategory,Category thirdCategory,Category forthCategory){
        for (int i = 0; i < Database.getInstance().getAllUsers().size(); i++) {
            if(Database.getInstance().getAllUsers().get(i).getUserId().equals(userid)){
                Database.getInstance().getAllUsers().get(i).getFavoriteCategory().add(firstCategory);
                Database.getInstance().getAllUsers().get(i).getFavoriteCategory().add(secondCategory);
                Database.getInstance().getAllUsers().get(i).getFavoriteCategory().add(thirdCategory);
                Database.getInstance().getAllUsers().get(i).getFavoriteCategory().add(forthCategory);
                break;
            }
            
        }
    }
    public static boolean login(String userName,String password){
        for(User x:Database.getInstance().getAllUsers()){
            if(x.getUserName().equals(userName) && x.getPassword().equals(password))
                return true;
        }
        return false;
    }
    public StringBuilder showAccountInfo(String userName){
        StringBuilder accountInfo = new StringBuilder();
        for(User x:Database.getInstance().getAllUsers()){
            if(x.getUserName().equals(userName)){
                accountInfo.append("User Name: ").append(x.getUserName()).append(" User password: ").append(x.getPassword());
            }
        }
        return accountInfo;
    }
    public void editAccountInfo(String NorP,String newNorP){
        if(NorP.equals("N")){
            for(User x:Database.getInstance().getAllUsers()){
                if(x.getUserName().equals(NorP)){
                    x.setUserName(newNorP);
                }
            }
        }
        else{
            for(User x:Database.getInstance().getAllUsers()){
                if(x.getPassword().equals(NorP)){
                    x.setPassword(newNorP);
                }
            }
            }
    }
    abstract public boolean createPlaylist(String choose,String userName,String playlistName);
    abstract public boolean addContentToPlaylist(String userName,Long playlistId,Long contentId);
    abstract public StringBuilder playContent(Long contentId);
    abstract boolean getPremium(String premiumSubscription);
    public void likeContent(Long contentId){

    }
    public StringBuilder searchContents(String contentName){
        return null;
    }
    public StringBuilder sortContents(String sortBy){
        return null;
    }
    public StringBuilder filterContent(String filterBy){
        return null;
    }
    public StringBuilder filterBy(String choose,String filterBy){
        return null;
    }
    public StringBuilder showPlaylists(String UserName){
        return null;
    }
    public StringBuilder showSuggestedContents(String userName){
        return null;
    }
    public void commentContent(String userName,Long contentId,String comment){

    }

    public void increaseCredit(double money,String userName){

    }
}
