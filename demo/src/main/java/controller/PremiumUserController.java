package controller;

import model.*;

import java.text.SimpleDateFormat;
import java.time.LocalDate;

public class PremiumUserController extends UserController{
    private static PremiumUserController instance;

    private PremiumUserController(){

    }
    public static PremiumUserController getInstance(){
        if(instance==null)
            instance=new PremiumUserController();
        return instance;
    }

    public boolean createPlaylist(String choose, String userName, String playlistName) {
        if (choose.equals("U")) {
            for (User user : Database.getInstance().getAllUsers()) {
                if (user.getUserName().equals(userName))
                    user.getUserPlaylists().add(new Playlist(playlistName));
            }
        } else {
            for (User user : Database.getInstance().getAllUsers()) {
                if (user.getUserName().equals(userName)&& user.getUserChannel()!=null)
                    user.getUserChannel().getChannelPlaylists().add(new Playlist(playlistName));
            }
        }
        return true;
    }

    public boolean addContentToPlaylist(String userName, Long playlistId, Long contentId) {
        for(User user: Database.getInstance().getAllUsers()){
            if(user.getUserName().equals(userName)){
                for(Playlist playlist1:user.getUserPlaylists()){
                    if(playlist1.getPlaylistId().equals(playlistId)){
                        for(Content content:Database.getInstance().getAllContents()){
                            if(content.getContentId()==contentId){
                                playlist1.getPlaylistContents().add(content);
                                return true;
                            }
                        }
                    }
                    else{
                        for(Playlist playlist: user.getUserChannel().getChannelPlaylists()){
                            if(playlist.getPlaylistId().equals(playlistId)){
                                for(Content content:Database.getInstance().getAllContents()){
                                    if(content.getContentId()==contentId){
                                        playlist1.getPlaylistContents().add(content);
                                        return true;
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

    public Content playContent(String userName,Long contentId) {

        for(Content content:Database.getInstance().getAllContents()){

            if(content.getContentId()==contentId){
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
        for (User user:Database.getInstance().getAllUsers()){
            if(user.getUserName().equals(userName) && user instanceof PermiumUser){
                if(user.getCredit()>=SubscriptionPremium.valueOf(premiumSubscription).getCost()){
                    LocalDate currentDate = LocalDate.now();
                    LocalDate dateAfterDurationDays = currentDate.plusDays(SubscriptionPremium.valueOf(premiumSubscription).getDuration());
                    ((PermiumUser) user).setEndSubscriptionDate(dateAfterDurationDays);
                    user.setCredit(user.getCredit()-SubscriptionPremium.valueOf(premiumSubscription).getCost());
                    return true;
                }
                else if(user.getCredit()<SubscriptionPremium.valueOf(premiumSubscription).getCost())
                    return false;

            }
        }
        return false;
    }

}
