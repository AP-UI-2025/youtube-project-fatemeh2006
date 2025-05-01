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
        if(choose.equals("U")){
            for(User user: Database.getInstance().getAllUsers()){
                 if(user.getUserName().equals(userName) && user.getCreatedPlaylist()==3 ){
                     return false;
                 }
                  else if(user.getUserName().equals(userName) && user.getCreatedPlaylist()<3 ){
                        user.getUserPlaylists().add(new Playlist(playlistName));
                        int createdPlaylists=user.getCreatedPlaylist()+1;
                         user.setCreatedPlaylist(createdPlaylists);
                         return true;
                }
            }
        }
        else{
            for(User user: Database.getInstance().getAllUsers()) {
               if (user.getUserName().equals(userName) && user.getUserChannel()!=null )
                  user.getUserChannel().getChannelPlaylists().add(new Playlist(playlistName));
                return true;
            }
        }
        return false;
    }


    public boolean addContentToPlaylist(String userName,Long playlistId,Long contentId){

        for(User user:Database.getInstance().getAllUsers()) {
            if(user.getUserName().equals(userName)) {
                for (Playlist playlist: user.getUserPlaylists()) {
                    if(playlist.getPlaylistId().equals(playlistId)) {
                        if (playlist.getAddedContents() == 10)
                            return false;
                        else {
                            for (Content content : Database.getInstance().getAllContents()) {
                                if (content.getContentId() == contentId && playlist.getAddedContents() < 10) {
                                    playlist.getPlaylistContents().add(content);
                                    return true;
                                }
                            }
                        }
                    }
                    else{
                        for(Playlist channelPlaylist:user.getUserChannel().getChannelPlaylists()){
                            if(channelPlaylist.getPlaylistId().equals(playlistId)){
                                if(channelPlaylist.getAddedContents()==10)
                                    return false;
                                else{
                                    for (Content channelContent : Database.getInstance().getAllContents()) {
                                        if (channelContent.getContentId() == contentId && channelPlaylist.getAddedContents() < 10){
                                            channelPlaylist.getPlaylistContents().add(channelContent);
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

    public Content playContent(String userName,Long contentId){

        for (Content content:Database.getInstance().getAllContents()){

            if(content.getContentId()==contentId && content.getIsExclusive())
                return null;

            else if(content.getContentId()==contentId){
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

//                int i=1;
//                SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//                content.setViewCount(content.getViewCount()+1);
//                StringBuilder contentInfo = new StringBuilder();
//                contentInfo.append("Name: ").append(content.getContentName()).append("Caption:\n").append(content.getContentCaption()).append("\nDuration: ")
//                        .append( String.format("%02d:%02d:%02d", content.getDuration().toHours(), content.getDuration().toMinutes()%60, content.getDuration().toSeconds()%60))
//                        .append("\nView count: ").append(content.getViewCount()).append("-Like count: ").append(content.getLikeCount())
//                        .append("\nCategory: ").append(content.getContentCategory().name())
//                        .append("\nlink: ").append(content.getContentLink()).append("\nCover: ").append(content.getContentCover())
//                        .append("\nPublish date: ").append(formatter.format(content.getPublishDate()));
//                if(content.getComments()!=null){
//                    for(Comment y:content.getComments()){
//                        contentInfo.append("\n").append(i).append("_").append("commenter: ").append(y.getCommenterUserName()).append("\ncomment text: ").append(y.getText()).append("\nComment Date: ").append(formatter.format(y.getCommentDate()));
//                        i++;
//                    }
//                }
//                if(content instanceof Video){
//                    contentInfo.append("\nVideo subtitle: ").append(((Video) content).getVideoSubtitle());
//                    if(content instanceof ShortVideo)
//                        contentInfo.append("\nSource name: ").append(((ShortVideo) content).getSourceName());
//                    else if(content instanceof NormalVideo)
//                        contentInfo.append("\nFormat: ").append(((NormalVideo) content).getBroadcastFormat().name()).append(" -Quality: ").append(((NormalVideo) content).getBroadcastQuality());
//                    else if(content instanceof LiveStream)
//                        contentInfo.append("\nOnline Viewers: ").append(((LiveStream) content).getOnlineViewer()).append("\nRelease Date : ").append(formatter.format(((LiveStream) content).getReleaseDate()));
//                }
//                else if(content instanceof Podcast){
//                    contentInfo.append("\nPodcast owner username: ").append(((Podcast) content).getPodcastOwnerUserName());
//                }

                content.setViewCount(content.getViewCount()+1);
                return content;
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
