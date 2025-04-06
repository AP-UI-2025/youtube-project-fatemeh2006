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
    public static String normalOrPremium(String userName){
        for (User user:Database.getInstance().getAllUsers()){
            if(user.getUserName().equals(userName)){
                if(user instanceof NormalUser)
                    return "normal";
                else if(user instanceof PermiumUser)
                    return "premium";
            }
        }
        return "not found";
    }
    public static boolean login(String userName,String password){
        for(User x:Database.getInstance().getAllUsers()){
            if(x.getUserName().equals(userName) && x.getPassword().equals(password) && !x.getIsBaned())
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
    abstract public  StringBuilder playContent(String userName,Long contentId);
    abstract boolean getPremium(String userName,String premiumSubscription);
    public static void likeContent(String userName,Long contentId){
        for (Content content:Database.getInstance().getAllContents() ){
            if(content.getContentId()==contentId) {
                content.setLikeCount(content.getLikeCount()+1);
                for (User user:Database.getInstance().getAllUsers()){
                    if(user.getUserName().equals(userName))
                        user.getFavoriteCategory().add(content.getContentCategory());
                }
            }
        }
    }
    public static StringBuilder searchContents(String userName,String contentNameOrChannelName){
        int j=1;
        StringBuilder search=new StringBuilder();
        for(Content content:Database.getInstance().getAllContents()){
            if(content.getContentName().equals(contentNameOrChannelName)){
                for (User user:Database.getInstance().getAllUsers()){
                    if(user.getUserName().equals(userName)){
                        if(user instanceof NormalUser){
                           search.append(NormalUserController.getInstance().playContent(userName,content.getContentId()));

                        }
                        else if(user instanceof  PermiumUser){
                            search.append(PremiumUserController.getInstance().playContent(userName,content.getContentId()));
                        }
                    }
                }
            }
        }
        for(User user:Database.getInstance().getAllUsers()){
            if(user.getUserChannel().getChannelName().equals(contentNameOrChannelName)){
                    search.append("\nChannel Id: ").append(user.getUserChannel().getChannelId()).append(" -Channel Name: ").append(user.getUserChannel().getChannelName());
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
    public static StringBuilder showPlaylists(String UserName){
        StringBuilder playlists=new StringBuilder();
        for (User user:Database.getInstance().getAllUsers()){
            if(user.getUserName().equals(UserName)){
                for(Playlist playlist:user.getUserPlaylists()){
                    playlists.append("\nplaylist name: ").append(playlist.getPlaylistName()).append(" - playlist id: ").append(playlist.getPlaylistId());
                }
            }
        }
        return playlists;
    }
    public static StringBuilder showChosenPlaylist(String userName,Long playlistId){
        StringBuilder chosenPlaylist=new StringBuilder("Playlist contents: ");
        for (User user:Database.getInstance().getAllUsers()){
            if(user.getUserName().equals(userName)){
                for (Playlist playlist:user.getUserPlaylists()){
                    if(playlist.getPlaylistId().equals(playlistId)){
                        for (Content content:playlist.getPlaylistContents()){
                              chosenPlaylist.append("\nContent name: ").append(content.getContentName()).append(" - Content id: ").append(content.getContentId());
                        }
                    }
                }
            }
        }
        return chosenPlaylist;
    }
    public static StringBuilder showSuggestedContents(String userName){
        StringBuilder suggestedContent=new StringBuilder("Suggested Contents:");
        int i=1;
        for (User user:Database.getInstance().getAllUsers()){
            if(user.getUserName().equals(userName)){
                for (Category category:user.getFavoriteCategory()){
                    for (Content content:Database.getInstance().getAllContents()){
                        if(content.getContentCategory().equals(category)){
                            suggestedContent.append("\n").append(i).append("_Content id: ").append(content.getContentId()).append(" - Content Name: ").append(content.getContentName());
                            i++;
                        }
                    }
                }
            }
        }

        return suggestedContent;
    }
    public static void commentContent(String userName,Long contentId,String commentText,Date commentDate){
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

    public static void increaseCredit(double money,String userName){
        for (User user:Database.getInstance().getAllUsers()){
            if(user.getUserName().equals(userName)){
                user.setCredit(user.getCredit()+money);
            }
        }
    }
}
