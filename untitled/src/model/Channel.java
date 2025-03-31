package model;

public class Channel {
    private final int channelId;
    private String channelName;
    private String channelCaption;
    private String channelCover;
    private String ownerUserName;

    private static int channelCounter;
    public Channel(){
        final String channelCode="20";
        channelCounter++;
        String stringChannelId=channelCode+channelCounter;
        this.channelId=Integer.parseInt(stringChannelId);
    }
}
