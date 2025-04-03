package model;

import java.util.ArrayList;

public class Playlist {
    private final Long playlistId;
    private String playlistName;
    private ArrayList<Content> playlistContents=new ArrayList<>();
    private static int playlistCounter;
    private int addedContents;

    public Playlist(String playlistName){
        this.playlistName=playlistName;
        final String playlistCode="40";
        playlistCounter++;
        String stringPlaylistId=playlistCode+playlistCounter;
        this.playlistId= (long) Integer.parseInt(stringPlaylistId);
    }

    public Long getPlaylistId() {
        return playlistId;
    }

    public String getPlaylistName() {
        return playlistName;
    }

    public void setPlaylistName(String playlistName) {
        this.playlistName = playlistName;
    }

    public ArrayList<Content> getPlaylistContents() {
        return playlistContents;
    }

    public void setPlaylistContents(ArrayList<Content> playlistContents) {
        this.playlistContents = playlistContents;
    }

    public int getAddedContents() {
        return addedContents;
    }

    public void setAddedContents(int addedContents) {
        this.addedContents = addedContents;
    }
}
