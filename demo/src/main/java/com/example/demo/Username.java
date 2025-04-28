package com.example.demo;

public class Username {

    private static Username instance;

    private Username(){

    }

    public static Username getInstance(){
        if(instance==null)
            instance=new Username();
        return instance;
    }


    private String username;
    private boolean isChannelMade;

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
}
