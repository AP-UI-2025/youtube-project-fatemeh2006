package model;

import javax.xml.crypto.Data;
import java.time.Duration;
import java.util.Date;

public class LiveStream extends Video{
    private int onlineViewer;
    private Data releaseDate;
    public LiveStream(String contentName, boolean isExclusive, String contentCaption, Duration duration, Date publishDate, Category contentCategory, String contentLink, String contentCover, String videoSubtitle,Date releaseDate){
        super(contentName, isExclusive, contentCaption,duration, publishDate,contentCategory,contentLink,contentCover,videoSubtitle);
        this.releaseDate= (Data) releaseDate;
    }

    public int getOnlineViewer() {
        return onlineViewer;
    }

    public void setOnlineViewer(int onlineViewer) {
        this.onlineViewer = onlineViewer;
    }

    public Data getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(Data releaseDate) {
        this.releaseDate = releaseDate;
    }
}
