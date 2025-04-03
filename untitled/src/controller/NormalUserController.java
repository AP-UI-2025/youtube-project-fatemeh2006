package controller;

import model.Content;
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

        for(User x:Database.getInstance().getAllUsers()) {
            if(x.getUserName().equals(userName)) {
                for (Playlist y: x.getUserPlaylists()) {
                    if(y.getPlaylistId().equals(playlistId)) {
                        if (y.getAddedContents() == 10)
                            return false;
                        else {
                            for (Content z : Database.getInstance().getAllContents()) {
                                if (z.getContentId() == contentId && y.getAddedContents() < 10) {
                                    y.getPlaylistContents().add(z);
                                    return true;
                                }
                            }
                        }
                    }
                    else{
                        for(Playlist a:x.getUserChannel().getChannelPlaylists()){
                            if(a.getPlaylistId().equals(playlistId)){
                                if(a.getAddedContents()==10)
                                    return false;
                                else{
                                    for (Content z : Database.getInstance().getAllContents()) {
                                        if (z.getContentId() == contentId && a.getAddedContents() < 10){
                                            a.getPlaylistContents().add(z);
                                            return true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
    public StringBuilder playContent(Long contentId){
        for (Content x:Database.getInstance().getAllContents()){
            if(x.getContentId()==contentId && x.getIsExclusive())
                return new StringBuilder("Sorry! you are not allowed to see this content!");
            else if(x.getContentId()==contentId){
                return new StringBuilder(" ");
            }
        }
        return null;
    }

    public boolean getPremium(String premiumSubscription) {
        return false;
    }



}
