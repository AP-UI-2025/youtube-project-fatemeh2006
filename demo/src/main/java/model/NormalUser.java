package model;

public class NormalUser extends User {
    private final static int maxPlaylist =3;
    private final static int maxPlaylistContent=10;


    public NormalUser(String userName,String password,String firstName,String lastName,String email,String phoneNumber,String profileCover){
        super(userName, password, firstName, lastName, email, phoneNumber, profileCover);
    }

    public static int getMaxPlaylist() {
        return maxPlaylist;
    }

    public static int getMaxPlaylistContent() {
        return maxPlaylistContent;
    }


}
