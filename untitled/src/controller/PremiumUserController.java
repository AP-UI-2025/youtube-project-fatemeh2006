package controller;

public class PremiumUserController extends UserController{

    public boolean createPlaylist(String choose, String userName, String playlistName) {
        return false;
    }


    public boolean addContentToPlaylist(String userName, Long playlistId, Long contentId) {
        return false;
    }


    boolean getPremium(String premiumSubscription) {
        return false;
    }
    
    StringBuilder showContent(Long contentId, String userName) {
        return null;
    }
}
