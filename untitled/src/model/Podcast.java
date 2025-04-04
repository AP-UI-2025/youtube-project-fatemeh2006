package model;

public class Podcast extends Content{
    private User podcastOwner;

    public Podcast(){
        super();
    }

    public User getPodcastOwnerUserName() {
        return podcastOwner;
    }

    public void setPodcastOwnerUserName(User podcastOwner) {
        this.podcastOwner = podcastOwner;
    }
}
