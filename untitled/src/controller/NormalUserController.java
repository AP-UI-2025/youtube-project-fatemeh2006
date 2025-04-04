package controller;

import model.*;

import java.text.SimpleDateFormat;
import java.time.LocalDate;

public class NormalUserController extends UserController{
    private static NormalUserController instance;

    private NormalUserController(){

    }
    public static NormalUserController getInstance(){
        if(instance==null)
            instance=new NormalUserController();
        return instance;
    }

    public boolean createPlaylist(String choose,String userName,String playlistName){
        if(choose.equals("C")){
            for(User x: Database.getInstance().getAllUsers()){
                 if(x.getUserName().equals(userName) && x.getCreatedPlaylist()==3 ){
                     return false;
                 }
                  else if(x.getUserName().equals(userName) && x.getCreatedPlaylist()<3 ){
                        x.getUserPlaylists().add(new Playlist(playlistName));
                        int createdPlaylists=x.getCreatedPlaylist()+1;
                         x.setCreatedPlaylist(createdPlaylists);
                         return true;
                }
            }
        }
        else{
            for(User x: Database.getInstance().getAllUsers()) {
               if (x.getUserName().equals(userName) )
                  x.getUserChannel().getChannelPlaylists().add(new Playlist(playlistName));
                return true;
            }
        }
        return false;
    }
    public boolean addContentToPlaylist(String userName,Long playlistId,Long contentId){

        for(User x:Database.getInstance().getAllUsers()) {
            if(x.getUserName().equals(userName)) {
                for (Playlist y: x.getUserPlaylists()) {
                    if(y.getPlaylistId().equals(playlistId)) {
                        if (y.getAddedContents() == 10)
                            return false;
                        else {
                            for (Content z : Database.getInstance().getAllContents()) {
                                if (z.getContentId() == contentId && y.getAddedContents() < 10) {
                                    y.getPlaylistContents().add(z);
                                    return true;
                                }
                            }
                        }
                    }
                    else{
                        for(Playlist a:x.getUserChannel().getChannelPlaylists()){
                            if(a.getPlaylistId().equals(playlistId)){
                                if(a.getAddedContents()==10)
                                    return false;
                                else{
                                    for (Content z : Database.getInstance().getAllContents()) {
                                        if (z.getContentId() == contentId && a.getAddedContents() < 10){
                                            a.getPlaylistContents().add(z);
                                            return true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
    public StringBuilder playContent(Long contentId){
        for (Content x:Database.getInstance().getAllContents()){
            if(x.getContentId()==contentId && x.getIsExclusive())
                return new StringBuilder("Sorry! you are not allowed to see this content!");
            else if(x.getContentId()==contentId){
                int i=1;
                SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                x.setViewCount(x.getViewCount()+1);
                StringBuilder contentInfo = new StringBuilder();
                contentInfo.append("Name: ").append(x.getContentName()).append("Caption:\n").append(x.getContentCaption()).append("\nDuration: ")
                        .append( String.format("%02d:%02d:%02d", x.getDuration().toHours(), x.getDuration().toMinutes()%60, x.getDuration().toSeconds()%60))
                        .append("\nView count: ").append(x.getViewCount()).append("-Like count: ").append(x.getLikeCount())
                        .append("\nCategory: ").append(x.getContentCategory().name())
                        .append("\nlink: ").append(x.getContentLink()).append("\nCover: ").append(x.getContentCover())
                        .append("\nPublish date: ").append(formatter.format(x.getPublishDate()));
                if(x.getComments()!=null){
                    for(Comment y:x.getComments()){
                        contentInfo.append("\n").append(i).append("_").append("commenter: ").append(y.getCommenterUserName()).append("\ncomment text: ").append(y.getText()).append("\nComment Date: ").append(formatter.format(y.getCommentDate()));
                        i++;
                    }
                }
                if(x instanceof Video){
                    contentInfo.append("\nVideo subtitle: ").append(((Video) x).getVideoSubtitle());
                    if(x instanceof ShortVideo)
                        contentInfo.append("\nSource name: ").append(((ShortVideo) x).getSourceName());
                    else if(x instanceof NormalVideo)
                        contentInfo.append("\nFormat: ").append(((NormalVideo) x).getBroadcastFormat().name()).append(" -Quality: ").append(((NormalVideo) x).getBroadcastQuality());
                    else if(x instanceof LiveStream)
                        contentInfo.append("\nOnline Viewers: ").append(((LiveStream) x).getOnlineViewer()).append("\nRelease Date : ").append(formatter.format(((LiveStream) x).getReleaseDate()));
                }
                else if(x instanceof Podcast){
                    contentInfo.append("\nPodcast owner username: ").append(((Podcast) x).getPodcastOwnerUserName().getUserName());
                }

                return contentInfo;
            }
        }
        return null;
    }

    public boolean getPremium(String userName,String premiumSubscription) {
            for (User normalUser:Database.getInstance().getAllUsers()){
                if(normalUser.getUserName().equals(userName)){
                    if(normalUser.getCredit()>=SubscriptionPremium.valueOf(premiumSubscription).getCost()){
                       normalUser.setCredit(normalUser.getCredit()-SubscriptionPremium.valueOf(premiumSubscription).getCost());
                       Database.getInstance().getAllUsers().add(new PermiumUser(userName,normalUser.getPassword(),normalUser.getFirstName(),normalUser.getLastName(),normalUser.getEmail(),normalUser.getPhoneNumber(),normalUser.getProfileCover()));
                       for(User premiumUser:Database.getInstance().getAllUsers()){
                           if(premiumUser instanceof PermiumUser && premiumUser.getUserName().equals(userName)){
                               premiumUser.setCredit(normalUser.getCredit());
                               premiumUser.setUserPlaylists(normalUser.getUserPlaylists());
                               premiumUser.setUserChannel(normalUser.getUserChannel());
                               premiumUser.setSubscription(normalUser.getSubscription());
                               premiumUser.setFavoriteCategory(normalUser.getFavoriteCategory());
                               LocalDate currentDate = LocalDate.now();
                               LocalDate dateAfterDurationDays = currentDate.plusDays(SubscriptionPremium.valueOf(premiumSubscription).getDuration());
                               ((PermiumUser) premiumUser).setEndSubscriptionDate(dateAfterDurationDays);
                               Database.getInstance().getAllUsers().remove(normalUser);
                               return true;
                           }
                       }
                    }
                    else if(normalUser.getCredit()<SubscriptionPremium.valueOf(premiumSubscription).getCost())
                        return false;
                }
            }
        return false;
    }



}
