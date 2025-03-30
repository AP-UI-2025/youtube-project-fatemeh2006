package model;

public class Podcast extends Content{
    private String podcastOwnerUserName;

    public Podcast(){
        super();
    }

    public String getPodcastOwnerUserName() {
        return podcastOwnerUserName;
    }

    public void setPodcastOwnerUserName(String podcastOwnerUserName) {
        this.podcastOwnerUserName = podcastOwnerUserName;
    }
}
