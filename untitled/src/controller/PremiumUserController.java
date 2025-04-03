package controller;

import model.Content;
import model.Database;
import model.Playlist;
import model.User;

public class PremiumUserController extends UserController{

    public boolean createPlaylist(String choose, String userName, String playlistName) {
        return false;
    }


    public boolean addContentToPlaylist(String userName, Long playlistId, Long contentId) {
        for(User x: Database.getInstance().getAllUsers()){
            if(x.getUserName().equals(userName)){
                for(Playlist y:x.getUserPlaylists()){
                    if(y.getPlaylistId().equals(playlistId)){
                        for(Content z:Database.getInstance().getAllContents()){
                            if(z.getContentId()==contentId){
                                y.getPlaylistContents().add(z);
                                return true;
                            }
                        }
                    }
                    else{
                        for(Playlist a: x.getUserChannel().getChannelPlaylists()){
                            if(a.getPlaylistId().equals(playlistId)){
                                for(Content z:Database.getInstance().getAllContents()){
                                    if(z.getContentId()==contentId){
                                        y.getPlaylistContents().add(z);
                                        return true;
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
    public StringBuilder playContent(Long contentId) {
        return null;
    }
    boolean getPremium(String premiumSubscription) {
        return false;
    }


}
