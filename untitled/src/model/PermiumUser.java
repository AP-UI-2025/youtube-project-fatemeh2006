package model;

import java.util.Date;

public class PermiumUser extends User{
    private Date endSubscriptionDate;

    public PermiumUser(){
        super();
    }

    public Date getEndSubscriptionDate() {
        return endSubscriptionDate;
    }

    public void setEndSubscriptionDate(Date endSubscriptionDate) {
        this.endSubscriptionDate = endSubscriptionDate;
    }
}
