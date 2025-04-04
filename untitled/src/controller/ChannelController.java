package controller;

import model.*;

import java.time.Duration;
import java.util.Date;

public class ChannelController {
    private static ChannelController instance;

    private ChannelController(){

    }
    public static ChannelController getInstance() {
        if (instance == null)
            instance = new ChannelController();
        return instance;
    }

    public void subscribeChannel(String userName,Long channelId){
        for(User user: Database.getInstance().getAllUsers()){
            if(user.getUserName().equals(userName)){
                for(User channelOwner:Database.getInstance().getAllUsers()){
                    if(channelOwner.getUserChannel().getChannelId().equals(channelId)){
                        user.getSubscription().add(channelOwner.getUserChannel());
                        for (Playlist playlist:channelOwner.getUserChannel().getChannelPlaylists()){
                            for(Content content:playlist.getPlaylistContents()){
                                user.getFavoriteCategory().add(content.getContentCategory());
                            }
                        }
                    }
                }

            }
        }
    }
    public StringBuilder showSubscription(String userName){
        StringBuilder subscription=new StringBuilder();
        for (User user:Database.getInstance().getAllUsers()){
            if(user.getUserName().equals(userName))
            {
                subscription.append("\nChannel id: ").append(user.getUserChannel().getChannelId()).append(" - Channel name: ").append(user.getUserChannel().getChannelName());
            }
        }
        return subscription;
    }
    public StringBuilder showChannels(){
        StringBuilder channels=new StringBuilder();
        for (User user:Database.getInstance().getAllUsers()){
            channels.append("\nChannel id: ").append(user.getUserChannel().getChannelId()).append(" - Channel name: ").append(user.getUserChannel().getChannelName());
        }
        return channels;
    }
    public StringBuilder showChosenChannel(Long channelId){
        int i=1;
        StringBuilder channelInfo=new StringBuilder("channel info:");
        for (User user: Database.getInstance().getAllUsers()){
            if(user.getUserChannel().getChannelId().equals(channelId)){
                channelInfo.append("\nChannel name: ").append(user.getUserChannel().getChannelName())
                        .append("\n Channel caption: ").append(user.getUserChannel().getChannelCaption())
                        .append("\n Channel cover: ").append(user.getUserChannel().getChannelCover())
                        .append("\nChannel owner: ").append(user.getUserChannel().getOwner().getUserName());
                for (Playlist playlist:user.getUserChannel().getChannelPlaylists()){
                    channelInfo.append("\n").append(i).append("_").append("Playlist Name: ").append(playlist.getPlaylistName()).append("Playlist id: ").append(playlist.getPlaylistId());
                    i++;
                }
            }
        }
        return channelInfo;
    }
    public void createChannel(String userName,String channelName,String channelCaption,String channelCover){
        for (User user:Database.getInstance().getAllUsers()){
            if(user.getUserName().equals(userName)){
                user.setUserChannel(new Channel(channelName,channelCaption,channelCover,user));
            }
        }
    }
    public void viewChannel(Long channelId,String userName){
    }
    public void addPodcast(Long playlistId,String userName, boolean isExclusive, String contentName, String contentCaption, Duration duration, Category category, String contentLink, String contentCover, String owner,Date publishDate){
        for (User user:Database.getInstance().getAllUsers()){
            if(user.getUserName().equals(userName)){
                for (Playlist playlist:user.getUserChannel().getChannelPlaylists()){
                    if(playlist.getPlaylistId().equals(playlistId)){
                        Content newContent=new Podcast(contentName,isExclusive,contentCaption,duration,publishDate,category,contentLink,contentCover,owner);
                        playlist.getPlaylistContents().add(newContent);
                        playlist.setAddedContents(playlist.getAddedContents()+1);
                        Database.getInstance().getAllContents().add(newContent);
                    }
                }

            }
        }
    }
    public void addNormalVideo(String userName, String isExclusive, String contentName, String contentCaption, Duration duration, Category category, String contentLink, String contentCover, String subtitle, BroadcastFormat format, BroadcastQuality quality){

    }
    public void addShortVideo(String userName,String isExclusive,String contentName, String contentCaption, Duration duration,Category category,String contentLink,String contentCover,String subtitle,String audioTitle){

    }
    public void addLiveStream(String userName, String isExclusive, String contentName, String contentCaption, Duration duration, Category category, String contentLink, String contentCover, String subtitle, Date scheduledDate){

    }
    public StringBuilder showChannelContent(Long channelId,String userName){
        return null;
    }
    public StringBuilder showChannelSubscribers(Long channelId,String userName){
        return null;
    }
    public void editChannelInfo(String NorD,String newNorD){

    }


}
