package model;

import java.time.LocalDate;
import java.util.Date;

public class PermiumUser extends User{
    private LocalDate endSubscriptionDate;

    public PermiumUser(String userName,String password,String firstName,String lastName,String email,String phoneNumber,String profileCover){
        super(userName, password,firstName,lastName,email,phoneNumber,profileCover);
    }

    public LocalDate getEndSubscriptionDate() {
        return endSubscriptionDate;
    }

    public void setEndSubscriptionDate(LocalDate endSubscriptionDate) {
        this.endSubscriptionDate = endSubscriptionDate;
    }
}
