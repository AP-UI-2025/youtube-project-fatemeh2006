package controller;

import model.Database;
import model.Playlist;
import model.User;

public class NormalUserController extends UserController{
    private static NormalUserController instance;

    private NormalUserController(){

    }
    public static NormalUserController getInstance(){
        if(instance==null)
            instance=new NormalUserController();
        return instance;
    }

    public boolean createPlaylist(String choose,String userName,String playlistName){
        if(choose.equals("C")){
            for(User x: Database.getInstance().getAllUsers()){
                 if(x.getUserName().equals(userName) && x.getCreatedPlaylist()==3 ){
                     return false;
                 }
                  else if(x.getUserName().equals(userName) && x.getCreatedPlaylist()<3 ){
                        x.getUserPlaylists().add(new Playlist(playlistName));
                        int createdPlaylists=x.getCreatedPlaylist()+1;
                         x.setCreatedPlaylist(createdPlaylists);
                         return true;
                }
            }
        }
        else{
            for(User x: Database.getInstance().getAllUsers()) {
                if(x.getUserName().equals(userName) && x.getCreatedPlaylist()==3 ){
                    return false;
                }
               else if (x.getUserName().equals(userName) && x.getCreatedPlaylist() < 3)
                  x.getUserChannel().getChannelPlaylists().add(new Playlist(playlistName));
                int createdPlaylists= x.getCreatedPlaylist()+1;
                x.setCreatedPlaylist(createdPlaylists);
                return true;
            }
        }
        return false;
    }
    public boolean addContentToPlaylist(String userName,Long playlistId,Long contentId){

        return true;
    }

    public boolean getPremium(String premiumSubscription) {
        return false;
    }
    public StringBuilder showContent(Long contentId,String userName){
        return null;
    }



}
