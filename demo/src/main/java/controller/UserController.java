package controller;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.*;
import java.util.Date;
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
        Pattern emailPattern=Pattern.compile("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$");
        return emailPattern.matcher(email).matches();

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

    public static void chooseCategory(String username,Category firstCategory){

        for (int i = 0; i < Database.getInstance().getAllUsers().size(); i++) {

            if(Database.getInstance().getAllUsers().get(i).getUserName().equals(username)){
                    Database.getInstance().getAllUsers().get(i).getFavoriteCategory().add(firstCategory);
                break;
            }

        }
    }

    public static void chooseCategory(String username,Category firstCategory,Category secondCategory){

        for (int i = 0; i < Database.getInstance().getAllUsers().size(); i++) {

            if(Database.getInstance().getAllUsers().get(i).getUserName().equals(username)){

                Database.getInstance().getAllUsers().get(i).getFavoriteCategory().add(firstCategory);
                Database.getInstance().getAllUsers().get(i).getFavoriteCategory().add(secondCategory);
                break;
            }
        }
    }

    public static void chooseCategory(String username,Category firstCategory,Category secondCategory,Category thirdCategory){

        for (int i = 0; i < Database.getInstance().getAllUsers().size(); i++) {

            if(Database.getInstance().getAllUsers().get(i).getUserName().equals(username)){
                Database.getInstance().getAllUsers().get(i).getFavoriteCategory().add(firstCategory);
                Database.getInstance().getAllUsers().get(i).getFavoriteCategory().add(secondCategory);
                Database.getInstance().getAllUsers().get(i).getFavoriteCategory().add(thirdCategory);
                break;
            }

        }
    }
    public static void chooseCategory(String username,Category firstCategory,Category secondCategory,Category thirdCategory,Category forthCategory){

        for (int i = 0; i < Database.getInstance().getAllUsers().size(); i++) {

            if(Database.getInstance().getAllUsers().get(i).getUserName().equals(username)){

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
        for(User user:Database.getInstance().getAllUsers()){
            if(user.getUserName().equals(userName) && user.getPassword().equals(password) && !user.getIsBaned())
                return true;
        }
        return false;
    }

    public static User showAccountInfo(String userName){
       //StringBuilder accountInfo = new StringBuilder();

        for(User user:Database.getInstance().getAllUsers()){
            if(user.getUserName().equals(userName)){
//                int i=1;
//                int j=1;

//
//                accountInfo.append("\nUser Name: ").append(user.getUserName()).append("-User password: ").append(user.getPassword()).append("-Full Name: ").append(user.getFirstName()).append(user.getLastName()).append("\nPhone Number: ").append(user.getPhoneNumber()).append("-User profile Cover: ").append(user.getProfileCover());
//
//
//                if(user.getCredit()!=null)
//                {
//                    accountInfo.append("\nUser Credit: ").append(user.getCredit());
//                }
//                else if(user.getCredit()==null){
//                    accountInfo.append("\nUser Credit: ").append(0);
//                }
//
//
//                accountInfo.append("-User Id: ").append(user.getUserId());

                return user;
//                accountInfo.append("\nUser Playlists: ");
//                for(Playlist playlist:user.getUserPlaylists()){
//                    accountInfo.append("\n").append(i).append("_").append("Playlist Id: ").append(playlist.getPlaylistId()).append(" -Playlist Name: ").append(playlist.getPlaylistName());
//                    i++;
//                }


//                if(user.getUserChannel() != null)
//                {
//                    accountInfo.append("\nUser Channel Id: ").append(user.getUserChannel().getChannelId()).append(" -User Channel Name: ").append(user.getUserChannel().getChannelName());
//                }


//                if(user.getSubscription()!=null)
//                {
//                    accountInfo.append("\nSubscription: ");
//                    for (Channel y:user.getSubscription()){
//                        accountInfo.append("\n").append(j).append("-").append("Channel Id:").append(y.getChannelId()).append(" -Channel Name: ").append(y.getChannelName());
//                        j++;
//                    }
//                }


//                accountInfo.append("\nUser Favorite Categories: ");
//                for (Category y:user.getFavoriteCategory()){
//                    accountInfo.append("\n").append(y.name()).append(" ");
//                }


            }
        }
        return null;
    }

    public static void editAccountInfo(String userName, String NorP, String newNorP){
        if(NorP.equals("N")){
            for(User user:Database.getInstance().getAllUsers()){
                if(user.getUserName().equals(userName)){
                    user.setUserName(newNorP);
                }
            }
        }
        else{
            for(User user:Database.getInstance().getAllUsers()){
                if(user.getUserName().equals(userName)){
                    user.setPassword(newNorP);
                }
            }
            }
    }
//    abstract public boolean createPlaylist(String choose,String userName,String playlistName);
//    abstract public boolean addContentToPlaylist(String userName,Long playlistId,Long contentId);
//    abstract public  StringBuilder playContent(String userName,Long contentId);
//    abstract boolean getPremium(String userName,String premiumSubscription);

     public static User showUserInfo(String username){
        for (User user:Database.getInstance().getAllUsers()){
            if(user.getUserName().equals(username))
                return user;
        }
        return null;
     }

    public static void likeContent(String userName,Long contentId){
        for (Content content:Database.getInstance().getAllContents() ){

            if(content.getContentId()==contentId) {

                content.setLikeCount(content.getLikeCount()+1);

                for (User user:Database.getInstance().getAllUsers()){

                    if(user.getUserName().equals(userName)) {
                        boolean isTheSame=true;

                        for (Category category:user.getFavoriteCategory()) {

                            if (category.equals(content.getContentCategory())) {
                                isTheSame = false;
                                break;
                            }

                        }

                        if(isTheSame)
                            user.getFavoriteCategory().add(content.getContentCategory());
                    }
                }
            }
        }
    }

    public static void unLikeContent(String userName,Long contentId){

        for (Content content:Database.getInstance().getAllContents() ){
            if(content.getContentId()==contentId) {
                content.setLikeCount(content.getLikeCount()-1);
            }
        }

    }
    public static ArrayList<Content> searchContents(String userName,String contentNameOrChannelName){
        int j=1;
        //StringBuilder search=new StringBuilder(" : ");
        ArrayList<Content> searchedContents=new ArrayList<>();
        for(Content content:Database.getInstance().getAllContents()){
            if(content.getContentName().equals(contentNameOrChannelName)){
                for (User user:Database.getInstance().getAllUsers()){
                    if(user.getUserName().equals(userName)){
                        if(user instanceof NormalUser){
                           //search.append(NormalUserController.getInstance().playContent(userName,content.getContentId()));
                            searchedContents.add(content);
                        }
                        else if(user instanceof  PermiumUser){
                          //  search.append(PremiumUserController.getInstance().playContent(userName,content.getContentId()));
                            searchedContents.add(content);
                        }
                    }
                }
            }
        }
//        for(User user:Database.getInstance().getAllUsers()){
//            if( user.getUserChannel()!=null && user.getUserChannel().getChannelName().equals(contentNameOrChannelName)){
//                  //  search.append("\nChannel Id: ").append(user.getUserChannel().getChannelId()).append(" -Channel Name: ").append(user.getUserChannel().getChannelName());
//            }
//        }
        return searchedContents;
    }

     public static ArrayList<Channel> searchChannels(String userName,String contentNameOrChannelName){
        ArrayList<Channel>searchedChannels=new ArrayList<>();

         for(User user:Database.getInstance().getAllUsers()){
             if( user.getUserChannel()!=null && user.getUserChannel().getChannelName().equals(contentNameOrChannelName)){
                 //  search.append("\nChannel Id: ").append(user.getUserChannel().getChannelId()).append(" -Channel Name: ").append(user.getUserChannel().getChannelName());
                 searchedChannels.add(user.getUserChannel());
             }
         }
         return searchedChannels;
     }


    public  static StringBuilder sortContents(String sortBy) {
        ArrayList<Content> contents = Database.getInstance().getAllContents();
        int size = contents.size();

        if (sortBy.equals("L")) {
            for (int i = 0; i < size - 1; i++) {
                for (int j = 0; j < size - 1 - i; j++) {
                    if (contents.get(j).getLikeCount() > contents.get(j + 1).getLikeCount()) {
                        Content temp = contents.get(j);
                        contents.set(j, contents.get(j + 1));
                        contents.set(j + 1, temp);
                    }
                }
            }
        } else if (sortBy.equals("V")) {
            for (int i = 0; i < size - 1; i++) {
                for (int j = 0; j < size - 1 - i; j++) {
                    if (contents.get(j).getViewCount() > contents.get(j + 1).getViewCount()) {
                        Content temp = contents.get(j);
                        contents.set(j, contents.get(j + 1));
                        contents.set(j + 1, temp);
                    }
                }
            }
        }
            Database.getInstance().setAllContents(contents);
            return AdminController.getInstance().showAllContents();
    }
    public static StringBuilder filterContent(String filterBy){
        ArrayList<Content>filteredContents=new ArrayList<>();
        if(filterBy.equals("V")){
            for (Content content:Database.getInstance().getAllContents()){
                if(content instanceof Video)
                    filteredContents.add(content);
            }
        }
        else if(filterBy.equals("P")){
            for (Content content:Database.getInstance().getAllContents()){
                if(content instanceof Podcast)
                    filteredContents.add(content);
            }
        }
        StringBuilder allContents=new StringBuilder();
        for(Content content:filteredContents){
            int i=1;
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            StringBuilder contentInfo = new StringBuilder();
            contentInfo.append("\nID: ").append(content.getContentId()).append("\nName: ").append(content.getContentName()).append("Caption:\n").append(content.getContentCaption()).append("\nDuration: ")
                    .append( String.format("%02d:%02d:%02d", content.getDuration().toHours(), content.getDuration().toMinutes()%60, content.getDuration().toSeconds()%60))
                    .append("\nView count: ").append(content.getViewCount()).append("-Like count: ").append(content.getLikeCount())
                    .append("\nCategory: ").append(content.getContentCategory().name())
                    .append("\nlink: ").append(content.getContentLink()).append("\nCover: ").append(content.getContentCover())
                    .append("\nPublish date: ").append(formatter.format(content.getPublishDate()));
            if(content.getComments()!=null){
                for(Comment comment:content.getComments()){
                    contentInfo.append("\n").append(i).append("_").append("commenter: ").append(comment.getCommenterUserName()).append("\ncomment text: ").append(comment.getText()).append("\nComment Date: ").append(formatter.format(comment.getCommentDate()));
                    i++;
                }
            }
            if(content instanceof Video){
                contentInfo.append("\nVideo subtitle: ").append(((Video) content).getVideoSubtitle());
                if(content instanceof ShortVideo)
                    contentInfo.append("\nSource name: ").append(((ShortVideo) content).getSourceName());
                else if(content instanceof NormalVideo)
                    contentInfo.append("\nFormat: ").append(((NormalVideo) content).getBroadcastFormat().name()).append(" -Quality: ").append(((NormalVideo) content).getBroadcastQuality());
                else if(content instanceof LiveStream)
                    contentInfo.append("\nOnline Viewers: ").append(((LiveStream) content).getOnlineViewer()).append("\nRelease Date : ").append(formatter.format(((LiveStream) content).getReleaseDate()));
            }
            else if(content instanceof Podcast){
                contentInfo.append("\nPodcast owner username: ").append(((Podcast) content).getPodcastOwnerUserName());
            }
            allContents.append(contentInfo);
        }
        return allContents;
    }
    public static StringBuilder filterBy(String choose,String filterBy){
        ArrayList<Content>filteredContents=new ArrayList<>();
        for (Content content:Database.getInstance().getAllContents()){
            if(content.getContentCategory().equals(Category.valueOf(filterBy)))
                filteredContents.add(content);
        }
        StringBuilder allContents=new StringBuilder();
        for(Content content:filteredContents){
            int i=1;
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            StringBuilder contentInfo = new StringBuilder();
            contentInfo.append("\nID: ").append(content.getContentId()).append("\nName: ").append(content.getContentName()).append("Caption:\n").append(content.getContentCaption()).append("\nDuration: ")
                    .append( String.format("%02d:%02d:%02d", content.getDuration().toHours(), content.getDuration().toMinutes()%60, content.getDuration().toSeconds()%60))
                    .append("\nView count: ").append(content.getViewCount()).append("-Like count: ").append(content.getLikeCount())
                    .append("\nCategory: ").append(content.getContentCategory().name())
                    .append("\nlink: ").append(content.getContentLink()).append("\nCover: ").append(content.getContentCover())
                    .append("\nPublish date: ").append(formatter.format(content.getPublishDate()));
            if(content.getComments()!=null){
                for(Comment comment:content.getComments()){
                    contentInfo.append("\n").append(i).append("_").append("commenter: ").append(comment.getCommenterUserName()).append("\ncomment text: ").append(comment.getText()).append("\nComment Date: ").append(formatter.format(comment.getCommentDate()));
                    i++;
                }
            }
            if(content instanceof Video){
                contentInfo.append("\nVideo subtitle: ").append(((Video) content).getVideoSubtitle());
                if(content instanceof ShortVideo)
                    contentInfo.append("\nSource name: ").append(((ShortVideo) content).getSourceName());
                else if(content instanceof NormalVideo)
                    contentInfo.append("\nFormat: ").append(((NormalVideo) content).getBroadcastFormat().name()).append(" -Quality: ").append(((NormalVideo) content).getBroadcastQuality());
                else if(content instanceof LiveStream)
                    contentInfo.append("\nOnline Viewers: ").append(((LiveStream) content).getOnlineViewer()).append("\nRelease Date : ").append(formatter.format(((LiveStream) content).getReleaseDate()));
            }
            else if(content instanceof Podcast){
                contentInfo.append("\nPodcast owner username: ").append(((Podcast) content).getPodcastOwnerUserName());
            }
            allContents.append(contentInfo);
        }
        return allContents;
    }

    public static ArrayList<Playlist> showPlaylists(String UserName){
        //StringBuilder playlists=new StringBuilder();

        ArrayList<Playlist>allPlaylist=new ArrayList<>();

        for (User user:Database.getInstance().getAllUsers()){
            if(user.getUserName().equals(UserName)){
                for(Playlist playlist:user.getUserPlaylists()){
                   // playlists.append("\nplaylist name: ").append(playlist.getPlaylistName()).append(" - playlist id: ").append(playlist.getPlaylistId());
                    allPlaylist.add(playlist);
                }

            }
        }
        return allPlaylist;
    }

    public static ArrayList<Content> showChosenPlaylist(String userName,Long playlistId){
        //StringBuilder chosenPlaylist=new StringBuilder("Playlist contents: ");

        ArrayList<Content> playlistContent=new ArrayList<>();

        for (User user:Database.getInstance().getAllUsers()){
            if(user.getUserName().equals(userName)){
                for (Playlist playlist:user.getUserPlaylists()){
                    if(playlist.getPlaylistId().equals(playlistId)){
                        for (Content content:playlist.getPlaylistContents()){
                             // chosenPlaylist.append("\nContent name: ").append(content.getContentName()).append(" - Content id: ").append(content.getContentId());

                            playlistContent.add(content);

                        }
                    }
                }
            }
        }
        return playlistContent;
    }

    public static ArrayList<Content> showSuggestedContents(String userName){
        //StringBuilder suggestedContent=new StringBuilder("Suggested Contents:");
         ArrayList<Content>suggestedContents=new ArrayList<>();
        int i=1;
        for (User user:Database.getInstance().getAllUsers()){
            if(user.getUserName().equals(userName)){
                for (Category category:user.getFavoriteCategory()){
                    for (Content content:Database.getInstance().getAllContents()){
                        if(content.getContentCategory().equals(category)){
                            //suggestedContent.append("\n").append(i).append("_Content id: ").append(content.getContentId()).append(" - Content Name: ").append(content.getContentName());
                            suggestedContents.add(content);
                            i++;
                        }
                    }
                }
            }
        }
        return suggestedContents;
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
                if(user.getCredit()!=null)
                {
                    user.setCredit(user.getCredit()+money);
                }
                else
                    user.setCredit(money);
            }
        }
    }
}


