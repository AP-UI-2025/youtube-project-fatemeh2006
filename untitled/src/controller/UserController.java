package controller;

import java.util.regex.*;
import model.*;

public class UserController {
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

    }
    public static Long registration(String userName,String password,String firstName,String lastName,String email,String phoneNumber,String profileCover){
        Database.getInstance().getAllUsers().add(new NormalUser(userName,password,firstName,lastName,email,phoneNumber,profileCover));
        registeredUsers++;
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
    

}
