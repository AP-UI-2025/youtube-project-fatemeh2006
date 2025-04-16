package model;

public enum SubscriptionPremium {
    BRONZE(30,5),SILVER(60,9),GOLD(180,14);
    private final int duration;
    private final int cost;
    SubscriptionPremium(int duration,int cost){
        this.duration=duration;
        this.cost=cost;
    }
    public int getDuration(){
        return duration;
    }
    public int getCost(){
        return cost;
    }
}
