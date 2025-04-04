package controller;

import model.*;

import java.text.SimpleDateFormat;
import java.time.LocalDate;

public class PremiumUserController extends UserController{

    public boolean createPlaylist(String choose, String userName, String playlistName) {
        if (choose.equals("C")) {
            for (User x : Database.getInstance().getAllUsers()) {
                if (x.getUserName().equals(userName))
                    x.getUserPlaylists().add(new Playlist(playlistName));
            }
        } else {
            for (User x : Database.getInstance().getAllUsers()) {
                if (x.getUserName().equals(userName))
                    x.getUserChannel().getChannelPlaylists().add(new Playlist(playlistName));
            }
        }
        return true;
    }
    public boolean addContentToPlaylist(String userName, Long playlistId, Long contentId) {
        for(User x: Database.getInstance().getAllUsers()){
            if(x.getUserName().equals(userName)){
                for(Playlist y:x.getUserPlaylists()){
                    if(y.getPlaylistId().equals(playlistId)){
                        for(Content z:Database.getInstance().getAllContents()){
                            if(z.getContentId()==contentId){
                                y.getPlaylistContents().add(z);
                                return true;
                            }
                        }
                    }
                    else{
                        for(Playlist a: x.getUserChannel().getChannelPlaylists()){
                            if(a.getPlaylistId().equals(playlistId)){
                                for(Content z:Database.getInstance().getAllContents()){
                                    if(z.getContentId()==contentId){
                                        y.getPlaylistContents().add(z);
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
    public StringBuilder playContent(Long contentId) {
        for(Content x:Database.getInstance().getAllContents()){
            if(x.getContentId()==contentId){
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
    boolean getPremium(String userName,String premiumSubscription) {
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
