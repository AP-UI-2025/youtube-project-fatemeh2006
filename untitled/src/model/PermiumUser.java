package model;

import java.util.Date;

public class PermiumUser extends User{
    private Date endSubscriptionDate;

    public PermiumUser(String userName,String password,String firstName,String lastName,String email,String phoneNumber,String profileCover){
        super(userName, password,firstName,lastName,email,phoneNumber,profileCover);
    }

    public Date getEndSubscriptionDate() {
        return endSubscriptionDate;
    }

    public void setEndSubscriptionDate(Date endSubscriptionDate) {
        this.endSubscriptionDate = endSubscriptionDate;
    }
}
