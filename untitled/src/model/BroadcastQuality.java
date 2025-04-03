package model;

public enum BroadcastQuality {
    lOW(360),MID(720),HIGH(1080);
    private final int quality;

    BroadcastQuality(int quality){
        this.quality=quality;
    }

    public int getQuality() {
        return quality;
    }
}
