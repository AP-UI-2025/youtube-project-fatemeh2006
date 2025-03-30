package model;

public class NormalVideo extends Video{
    private BroadcastQuality broadcastQuality;
    private BroadcastFormat broadcastFormat;

    public NormalVideo(){
        super();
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
