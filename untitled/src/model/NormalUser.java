package model;

public class NormalUser extends User {
    private final static int maxPlaylist =3;
    private final static int maxPlaylistContent=10;

    public NormalUser(){
        super();
    }

    public static int getMaxPlaylist() {
        return maxPlaylist;
    }

    public static int getMaxPlaylistContent() {
        return maxPlaylistContent;
    }
}
