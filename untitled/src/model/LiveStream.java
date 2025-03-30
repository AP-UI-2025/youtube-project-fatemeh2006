package model;

import javax.xml.crypto.Data;

public class LiveStream extends Video{
    private int onlineViewer;
    private Data releaseDate;
    public LiveStream(){
        super();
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
