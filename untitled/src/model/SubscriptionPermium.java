package model;

public enum SubscriptionPermium {
    BRONZE(30,5),SILVER(60,9),GOLD(180,14);
    private final int duration;
    private final int cost;
    SubscriptionPermium(int duration,int cost){
        this.duration=duration;
        this.cost=cost;
    }
    int getDuration(){
        return duration;
    }
    int getCost(){
        return cost;
    }
}
