package controller;

import model.Database;
import model.Playlist;
import model.User;

public class NormalUserController extends UserController{
    private static int createdPlaylists;
    private static NormalUserController instance;

    private NormalUserController(){

    }
    public static NormalUserController getInstance(){
        if(instance==null)
            instance=new NormalUserController();
        return instance;
    }

    public void createPlaylist(String userName,String playlistName){
        for(User x: Database.getInstance().getAllUsers()){
            if(x.getUserName().equals(userName) && createdPlaylists<3){
                x.getUserPlaylists().add(new Playlist(playlistName));
            }
        }
        createdPlaylists++;
    }
}
