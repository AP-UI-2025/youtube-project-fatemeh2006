package model;

//import javax.xml.crypto.Data;
import java.time.Duration;
import java.time.LocalDate;
import java.util.Date;

public class LiveStream extends Video{
    private int onlineViewer;
    private LocalDate releaseDate;
    public LiveStream(String contentName, boolean isExclusive, String contentCaption, Duration duration, Date publishDate, Category contentCategory, String contentLink, String contentCover, String videoSubtitle,LocalDate releaseDate){
        super(contentName, isExclusive, contentCaption,duration, publishDate,contentCategory,contentLink,contentCover,videoSubtitle);
        this.releaseDate= releaseDate;
    }

    public int getOnlineViewer() {
        return onlineViewer;
    }

    public void setOnlineViewer(int onlineViewer) {
        this.onlineViewer = onlineViewer;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }
}
