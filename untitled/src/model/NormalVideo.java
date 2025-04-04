package model;

import java.time.Duration;
import java.util.Date;

public class NormalVideo extends Video{
    private BroadcastQuality broadcastQuality;
    private BroadcastFormat broadcastFormat;

    public NormalVideo(String contentName, boolean isExclusive, String contentCaption, Duration duration, Date publishDate, Category contentCategory, String contentLink, String contentCover, String videoSubtitle,BroadcastQuality broadcastQuality,BroadcastFormat broadcastFormat){
        super(contentName,isExclusive,contentCaption,duration,publishDate,contentCategory,contentLink,contentCover,videoSubtitle);
        this.broadcastFormat=broadcastFormat;
        this.broadcastQuality=broadcastQuality;
    }

    public BroadcastQuality getBroadcastQuality() {
        return broadcastQuality;
    }

    public void setBroadcastQuality(BroadcastQuality broadcastQuality) {
        this.broadcastQuality = broadcastQuality;
    }

    public BroadcastFormat getBroadcastFormat() {
        return broadcastFormat;
    }

    public void setBroadcastFormat(BroadcastFormat broadcastFormat) {
        this.broadcastFormat = broadcastFormat;
    }
}
