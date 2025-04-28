package model;

import java.util.ArrayList;

abstract  public class User extends Account {
    private Double credit;
    private final Long userId;
    private ArrayList<Playlist> userPlaylists = new ArrayList <>();
    private Channel userChannel;
    private ArrayList<Channel> subscription =new ArrayList<>();
    private ArrayList<Category> favoriteCategory=new ArrayList<>();
    private static int createdPlaylist;
    public boolean isBaned=false;
    private boolean isChannelMade;

    private static int userCounter;
    public User(String userName,String password,String firstName,String lastName,String email,String phoneNumber,String profileCover){
        super(userName, password, firstName, lastName, email, phoneNumber, profileCover);
        final String userCode="30";
        userCounter++;
        String stringUserId=userCode+ userCounter;
        this.userId= (long) Integer.parseInt(stringUserId);
    }

    public Double getCredit() {
        return credit;
    }

    public void setCredit(Double credit) {
        this.credit = credit;
    }

    public Long getUserId() {
        return userId;
    }

    public ArrayList<Playlist> getUserPlaylists() {
        return userPlaylists;
    }

    public void setUserPlaylists(ArrayList<Playlist> userPlaylists) {
        this.userPlaylists = userPlaylists;
    }

    public Channel getUserChannel() {
        return userChannel;
    }

    public void setUserChannel(Channel userChannel) {
        this.userChannel = userChannel;
    }

    public ArrayList<Channel> getSubscription() {
        return subscription;
    }

    public void setSubscription(ArrayList<Channel> subscription) {
        this.subscription = subscription;
    }

    public ArrayList<Category> getFavoriteCategory() {
        return favoriteCategory;
    }

    public void setFavoriteCategory(ArrayList<Category> favoriteCategory) {
        this.favoriteCategory = favoriteCategory;
    }
    public int getCreatedPlaylist() {
        return createdPlaylist;
    }
    public void setCreatedPlaylist(int createdPlaylist){
        this.createdPlaylist =createdPlaylist;
    }

    public boolean getIsBaned() {
        return isBaned;
    }

    public void setIsBaned(boolean isBand) {
        isBaned = isBand;
    }

    public boolean getIsChannelMade() {
        return isChannelMade;
    }

    public void setIsChannelMade(boolean channelMade) {
        isChannelMade = channelMade;
    }
}
