package model;

import java.time.Duration;
import java.util.Date;

abstract public class Video extends Content{
    private String videoSubtitle;
    public Video(String contentName, boolean isExclusive, String contentCaption, Duration duration, Date publishDate, Category contentCategory, String contentLink, String contentCover,String videoSubtitle){
        super( contentName, isExclusive, contentCaption,duration, publishDate,contentCategory,contentLink,contentCover);
        this.videoSubtitle=videoSubtitle;
    }

    public String getVideoSubtitle() {
        return videoSubtitle;
    }

    public void setVideoSubtitle(String videoSubtitle){
        this.videoSubtitle=videoSubtitle;
    }
}
