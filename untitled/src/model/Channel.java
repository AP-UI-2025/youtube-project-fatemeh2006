package model;

import java.util.ArrayList;

public class Channel {
    private final Long channelId;
    private String channelName;
    private String channelCaption;
    private String channelCover;
    private User owner;
    private ArrayList<Playlist> channelPlaylists=new ArrayList<>();
    private ArrayList<User>followers=new ArrayList<>();
    private ArrayList<Content>channelContents=new ArrayList<>();

    private static int channelCounter;
    public Channel(String channelName,String channelCaption,String channelCover,User owner){
        this.channelName=channelName;
        this.channelCaption=channelCaption;
        this.channelCover=channelCover;
        this.owner=owner;
        final String channelCode="20";
        channelCounter++;
        String stringChannelId=channelCode+channelCounter;
        this.channelId=(long )Integer.parseInt(stringChannelId);
    }

    public Long getChannelId() {
        return channelId;
    }

    public String getChannelName() {
        return channelName;
    }

    public void setChannelName(String channelName) {
        this.channelName = channelName;
    }

    public String getChannelCaption() {
        return channelCaption;
    }

    public void setChannelCaption(String channelCaption) {
        this.channelCaption = channelCaption;
    }

    public String getChannelCover() {
        return channelCover;
    }

    public void setChannelCover(String channelCover) {
        this.channelCover = channelCover;
    }

    public User getOwner() {
        return owner;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }

    public ArrayList<Playlist> getChannelPlaylists() {
        return channelPlaylists;
    }

    public void setChannelPlaylists(ArrayList<Playlist> channelPlaylists) {
        this.channelPlaylists = channelPlaylists;
    }

    public ArrayList<User> getFollowers() {
        return followers;
    }

    public void setFollowers(ArrayList<User> followers) {
        this.followers = followers;
    }

    public ArrayList<Content> getChannelContents() {
        return channelContents;
    }

    public void setChannelContents(ArrayList<Content> channelContents) {
        this.channelContents = channelContents;
    }
}
