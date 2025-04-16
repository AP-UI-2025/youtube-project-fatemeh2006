package model;

//import javax.xml.crypto.Data;
import java.time.Duration;
import java.util.Date;

public class LiveStream extends Video{
    private int onlineViewer;
    private Date releaseDate=new Date();
    public LiveStream(String contentName, boolean isExclusive, String contentCaption, Duration duration, Date publishDate, Category contentCategory, String contentLink, String contentCover, String videoSubtitle,Date releaseDate){
        super(contentName, isExclusive, contentCaption,duration, publishDate,contentCategory,contentLink,contentCover,videoSubtitle);
        this.releaseDate= releaseDate;
    }

    public int getOnlineViewer() {
        return onlineViewer;
    }

    public void setOnlineViewer(int onlineViewer) {
        this.onlineViewer = onlineViewer;
    }

    public Date getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(Date releaseDate) {
        this.releaseDate = releaseDate;
    }
}
