package controller;

import model.BroadcastFormat;
import model.BroadcastQuality;
import model.Category;
import model.User;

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

    }
    public StringBuilder showSubscription(String userName){
        return null;
    }
    public StringBuilder showChannels(){
        return null;
    }
    public void createChannel(String channelName,String channelCaption,String channelCover){

    }
    public void viewChannel(Long channelId,String userName){

    }
    public void addPodcast(String userName, String isExclusive, String contentName, String contentCaption, Duration duration, Category category, String contentLink, String contentCover, User owner){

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
