package controller;

import model.*;

import java.time.Duration;
import java.time.LocalDate;
import java.util.ArrayList;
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

                    if(channelOwner.getUserChannel()!=null && channelOwner.getUserChannel().getChannelId().equals(channelId)){

                        user.getSubscription().add(channelOwner.getUserChannel());
                        channelOwner.getUserChannel().getFollowers().add(user);

                        for (Playlist playlist:channelOwner.getUserChannel().getChannelPlaylists()){

                            for(Content content:playlist.getPlaylistContents()){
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
        }
    }

    public void unSubscribeChannel(String username,Long channelId) {

        for (User user : Database.getInstance().getAllUsers()) {
            if (user.getUserName().equals(username)) {

                for (User channelOwner : Database.getInstance().getAllUsers()) {

                    if (channelOwner.getUserChannel() != null && channelOwner.getUserChannel().getChannelId().equals(channelId)) {

                        user.getSubscription().remove(channelOwner.getUserChannel());
                        channelOwner.getUserChannel().getFollowers().remove(user);
                    }
                }
            }
        }

    }

    public ArrayList<Channel> showSubscription(String userName){

        //StringBuilder subscription=new StringBuilder();

        ArrayList<Channel> subscription = new ArrayList<>();

        for (User user:Database.getInstance().getAllUsers()){

            if( user.getUserName().equals(userName)) {

                for (Channel channel: user.getSubscription()){
                    subscription.add(channel);
                }

            }
        }
        return subscription;
    }

    public ArrayList<Channel> showChannels(){
        ArrayList<Channel>channels=new ArrayList<>();

        for (User user:Database.getInstance().getAllUsers()){
            if(user.getUserChannel()!=null)
                channels.add(user.getUserChannel());
        }
        return channels;
    }

    public Channel showChosenChannel(Long channelId){
//        int i=1;
//        StringBuilder channelInfo=new StringBuilder("channel info:");

        Channel channel;

        for (User user: Database.getInstance().getAllUsers()){

            if(user.getUserChannel()!=null && user.getUserChannel().getChannelId().equals(channelId)){

//                channelInfo.append("\nChannel name: ").append(user.getUserChannel().getChannelName())
//                        .append("\n Channel caption: ").append(user.getUserChannel().getChannelCaption())
//                        .append("\n Channel cover: ").append(user.getUserChannel().getChannelCover())
//                        .append("\nChannel owner: ").append(user.getUserChannel().getOwner().getUserName());
//                for (Playlist playlist:user.getUserChannel().getChannelPlaylists()){
//                    channelInfo.append("\n").append(i).append("_").append("Playlist Name: ").append(playlist.getPlaylistName()).append("Playlist id: ").append(playlist.getPlaylistId());
//                    i++;
//                }

                return user.getUserChannel();
            }
        }
        return null;
    }

    public void createChannel(String userName,String channelName,String channelCaption,String channelCover){
        for (User user:Database.getInstance().getAllUsers()){
            if(user.getUserName().equals(userName)){
                user.setUserChannel(new Channel(channelName,channelCaption,channelCover,user));
            }
        }
    }

    public ArrayList<Playlist> showChannelPlaylist(String username){
        ArrayList<Playlist> channelPlaylists=new ArrayList<>();
        for (User user: Database.getInstance().getAllUsers()){
            if(user.getUserChannel()!=null && user.getUserName().equals(username)){
                for (Playlist playlist:user.getUserChannel().getChannelPlaylists()) {
                    channelPlaylists.add(playlist);
                }
            }
        }
        return channelPlaylists;
    }

    public StringBuilder viewChannel(String userName){
        StringBuilder channel=new StringBuilder(" ");
        for (User user:Database.getInstance().getAllUsers()){
            if (user.getUserChannel()!=null && user.getUserName().equals(userName)){
                channel.append(showChosenChannel(user.getUserChannel().getChannelId()));
            }
        }
        return channel;
    }

    public void addPodcast(String userName, boolean isExclusive, String contentName, String contentCaption, Duration duration, Category category, String contentLink, String contentCover, String owner){
        for (User user:Database.getInstance().getAllUsers()){
            if(user.getUserChannel()!=null && user.getUserName().equals(userName)){
                        Content newContent=new Podcast(contentName,isExclusive,contentCaption,duration,new Date(),category,contentLink,contentCover,owner);
                        user.getUserChannel().getChannelContents().add(newContent);
                        Database.getInstance().getAllContents().add(newContent);
            }
        }
    }

    public void addNormalVideo(String userName, boolean isExclusive, String contentName, String contentCaption, Duration duration, Category category, String contentLink, String contentCover, String subtitle, BroadcastFormat format, BroadcastQuality quality){
        for(User user:Database.getInstance().getAllUsers()){
            if(user.getUserChannel()!=null &&user.getUserName().equals(userName)){
                Content newContent=new NormalVideo(contentName,isExclusive,contentCaption,duration,new Date(),category,contentLink,contentCover,subtitle,quality,format);
                user.getUserChannel().getChannelContents().add(newContent);
                Database.getInstance().getAllContents().add(newContent);
            }
        }

    }

    public boolean addShortVideo(String userName,boolean isExclusive,String contentName, String contentCaption, Duration duration,Category category,String contentLink,String contentCover,String subtitle,String audioTitle){
        if(duration.getSeconds()>30)
            return false;
        for(User user:Database.getInstance().getAllUsers()){
            if(user.getUserChannel()!=null &&user.getUserName().equals(userName)){
                Content newContent= new ShortVideo(contentName, isExclusive, contentCaption,duration, new Date(),category,contentLink,contentCover,subtitle,audioTitle);
                user.getUserChannel().getChannelContents().add(newContent);
                Database.getInstance().getAllContents().add(newContent);
                return true;
            }
        }
        return false;
    }

    public void addLiveStream(String userName, boolean isExclusive, String contentName, String contentCaption, Duration duration, Category category, String contentLink, String contentCover, String subtitle, LocalDate scheduledDate){
        for(User user:Database.getInstance().getAllUsers()){
            if(user.getUserChannel()!=null &&user.getUserName().equals(userName)){
                Content newContent= new LiveStream(contentName, isExclusive, contentCaption,duration, new Date(),category,contentLink,contentCover,subtitle,scheduledDate);
                user.getUserChannel().getChannelContents().add(newContent);
                Database.getInstance().getAllContents().add(newContent);
            }
        }

    }

    public StringBuilder showChannelContent(String userName){
        StringBuilder contents=new StringBuilder(" ");
        for (User user:Database.getInstance().getAllUsers()){
            if(user.getUserChannel()!=null && user.getUserName().equals(userName)){
                for (Content content:user.getUserChannel().getChannelContents())
                {
                    contents.append("\nContent name: ").append(content.getContentName()).append(" - Content Id: ").append(content.getContentId());
                }
            }
        }
        return contents;
    }

    public String contentType(Long contentId){

        for (Content content:Database.getInstance().getAllContents()){

            if(content.getContentId()==contentId){
                if(content instanceof Podcast)
                    return "Podcast";
                else
                    return "Video";
            }

        }

        return "";
    }

    public ArrayList<User> showChannelSubscribers(String userName) {

        ArrayList<User> followers=new ArrayList<>();
        for (User user : Database.getInstance().getAllUsers()) {
            if (user.getUserChannel()!=null &&user.getUserName().equals(userName)) {
                for (User follower : user.getUserChannel().getFollowers()){
                    followers.add(follower);
                }

            }
        }
        return followers;
    }

    public void editChannelInfo(String userName,String NorD,String newNorD){
        for (User user:Database.getInstance().getAllUsers()){
            if(user.getUserChannel()!=null &&user.getUserName().equals(userName)){
                if(NorD.equals("N"))
                    user.getUserChannel().setChannelName(newNorD);
                else if(NorD.equals("D"))
                  user.getUserChannel().setChannelCaption(newNorD);
            }
        }

    }


}
