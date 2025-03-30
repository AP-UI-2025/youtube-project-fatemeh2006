package model;

public class ShortVideo extends Video{
    private String sourceName;

    public ShortVideo(){
        super();
    }

    public String getSourceName() {
        return sourceName;
    }

    public void setSourceName(String sourceName) {
        this.sourceName = sourceName;
    }
}
