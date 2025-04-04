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
    public static StringBuilder showAccountInfo(String userName){
        StringBuilder accountInfo = new StringBuilder();
        for(User x:Database.getInstance().getAllUsers()){
            if(x.getUserName().equals(userName)){
                int i=1;
                int j=1;
                accountInfo.append("User Name: ").append(x.getUserName()).append("-User password: ").append(x.getPassword()).append("-Full Name: ").append(x.getFirstName()).append(x.getLastName()).append("\nPhone Number: ").append(x.getPhoneNumber()).append("-User profile Cover: ").append(x.getProfileCover());
                if(x.getCredit()!=null)
                {
                    accountInfo.append("\nUser Credit: ").append(x.getCredit());
                }
                else if(x.getCredit()==null){
                    accountInfo.append("\nUser Credit: ").append(0);
                }
                        accountInfo.append("-User Id: ").append(x.getUserId()).append("\nUser Playlists: ");
                for(Playlist y:x.getUserPlaylists()){
                    accountInfo.append("\n").append(i).append("_").append("Playlist Id: ").append(y.getPlaylistId()).append(" -Playlist Name: ").append(y.getPlaylistName());
                    i++;
                }
                if(x.getUserChannel() != null)
                {
                    accountInfo.append("\nUser Channel Id: ").append(x.getUserChannel().getChannelId()).append(" -User Channel Name: ").append(x.getUserChannel().getChannelName());
                }
                if(x.getSubscription()!=null)
                {
                    accountInfo.append("\nSubscription: ");
                    for (Channel y:x.getSubscription()){
                        accountInfo.append("\n").append(j).append("-").append("Channel Id:").append(y.getChannelId()).append(" -Channel Name: ").append(y.getChannelName());
                        j++;
                    }
                }
                accountInfo.append("\nUser Favorite Categories: ");
                for (Category y:x.getFavoriteCategory()){
                    accountInfo.append("\n").append(y.name()).append(" ");
                }
            }
        }
        return accountInfo;
    }
    public static void editAccountInfo(String userName, String NorP, String newNorP){
        if(NorP.equals("N")){
            for(User x:Database.getInstance().getAllUsers()){
                if(x.getUserName().equals(userName)){
                    x.setUserName(newNorP);
                }
            }
        }
        else{
            for(User x:Database.getInstance().getAllUsers()){
                if(x.getUserName().equals(userName)){
                    x.setPassword(newNorP);
                }
            }
            }
    }
    abstract public boolean createPlaylist(String choose,String userName,String playlistName);
    abstract public boolean addContentToPlaylist(String userName,Long playlistId,Long contentId);
    abstract public StringBuilder playContent(Long contentId);
    abstract boolean getPremium(String userName,String premiumSubscription);
    public void likeContent(Long contentId){
        for (Content x:Database.getInstance().getAllContents() ){
            if(x.getContentId()==contentId)
                x.setLikeCount(x.getLikeCount()+1);
        }
    }
    public StringBuilder searchContents(String contentNameOrChannelName){
        int j=1;
        StringBuilder search=new StringBuilder();
        for(Content x:Database.getInstance().getAllContents()){
            if(x.getContentName().equals(contentNameOrChannelName)){
                search.append(playContent(x.getContentId()));
            }
        }
        for(User y:Database.getInstance().getAllUsers()){
            if(y.getUserChannel().getChannelName().equals(contentNameOrChannelName)){
                    search.append("\nChannel Id: ").append(y.getUserChannel().getChannelId()).append(" -Channel Name: ").append(y.getUserChannel().getChannelName());
            }
        }
        return search;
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
    public void commentContent(String userName,Long contentId,String commentText,Date commentDate){
        for (User x: Database.getInstance().getAllUsers()){
            if(x.getUserName().equals(userName)){
                for (Content y: Database.getInstance().getAllContents()){
                    if(y.getContentId()==contentId){
                        y.getComments().add(new Comment(x,commentText,commentDate));
                    }
                }
            }
        }
    }

    public void increaseCredit(double money,String userName){
        for (User user:Database.getInstance().getAllUsers()){
            if(user.getUserName().equals(userName)){
                user.setCredit(user.getCredit()+money);
            }
        }
    }
}
