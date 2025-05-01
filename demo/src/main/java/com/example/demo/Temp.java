package com.example.demo;

import model.Content;

public class Temp {




    private String username;
    private boolean isChannelMade;
    //ساخت پلی لیست
    private String choosePlaylistPlace;
    //پلی لیست باز بشه
    private Long playlistID;
    private String chooseSpecialPlaylistPlace;

    private Long dearContentId;

    private Long channelId;

    private String whereAChannel;

    private String whereAContent;

    public String getWhereAContent() {
        return whereAContent;
    }

    public void setWhereAContent(String whereAContent) {
        this.whereAContent = whereAContent;
    }

    private static Temp instance;

    private Temp(){
        this.setChooseSpecialPlaylistPlace("U");
    }

    public String getWhereAChannel() {
        return whereAChannel;
    }

    public void setWhereAChannel(String whereAChannel) {
        this.whereAChannel = whereAChannel;
    }

    public static Temp getInstance(){
        if(instance==null)
            instance=new Temp();
        return instance;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public boolean getIsChannelMade() {
        return isChannelMade;
    }

    public void setChannelMade(boolean channelMade) {
        isChannelMade = channelMade;
    }

    public String getChoosePlaylistPlace() {

        return choosePlaylistPlace;
    }

    public void setChoosePlaylistPlace(String choosePlaylistPlace) {

        this.choosePlaylistPlace = choosePlaylistPlace;
    }

    public Long getPlaylistID() {
        return playlistID;
    }

    public void setPlaylistID(Long playlistID) {
        this.playlistID = playlistID;
    }

    public String getChooseSpecialPlaylistPlace() {
        return chooseSpecialPlaylistPlace;
    }

    public void setChooseSpecialPlaylistPlace(String chooseSpecialPlaylistPlace) {
        this.chooseSpecialPlaylistPlace = chooseSpecialPlaylistPlace;
    }

    public Long getDearContentId() {
        return dearContentId;
    }

    public void setDearContentId(Long dearContentId) {
        this.dearContentId = dearContentId;
    }

    public Long getChannelId() {
        return channelId;
    }

    public void setChannelId(Long channelId) {
        this.channelId = channelId;
    }
}
