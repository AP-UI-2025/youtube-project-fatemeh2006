package model;

abstract public class Video extends Content{
    private String videoSubtitle;
    public Video(){
        super();
    }

    public String getVideoSubtitle() {
        return videoSubtitle;
    }

    public void setVideoSubtitle(String videoSubtitle){
        this.videoSubtitle=videoSubtitle;
    }
}
