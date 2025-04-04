package model;

import java.time.Duration;
import java.util.Date;

public class ShortVideo extends Video{
    private String sourceName;

    public ShortVideo(String contentName, boolean isExclusive, String contentCaption, Duration duration, Date publishDate, Category contentCategory, String contentLink, String contentCover, String videoSubtitle,String sourceName){
        super(contentName, isExclusive, contentCaption,duration, publishDate,contentCategory,contentLink,contentCover,videoSubtitle);
        this.sourceName=sourceName;
    }

    public String getSourceName() {
        return sourceName;
    }

    public void setSourceName(String sourceName) {
        this.sourceName = sourceName;
    }
}
