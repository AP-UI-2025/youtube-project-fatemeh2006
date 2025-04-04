package model;

import java.time.Duration;
import java.util.Date;

public class Podcast extends Content{
    private String  podcastOwner;

    public Podcast(String contentName, boolean isExclusive, String contentCaption, Duration duration, Date publishDate, Category contentCategory, String contentLink, String contentCover,String podcastOwner){
        super(contentName,isExclusive,contentCaption,duration,publishDate,contentCategory,contentLink,contentCover);
        this.podcastOwner=podcastOwner;
    }

    public String getPodcastOwnerUserName() {
        return podcastOwner;
    }

    public void setPodcastOwnerUserName(String podcastOwner) {
        this.podcastOwner = podcastOwner;
    }
}
