package model;

public class Admin extends Account{
    private static Admin instance;
    private Admin(){
        super( "admin", "admin123","fatima","aflaki", "aflak.f.f@gmail.com","0913", "profileCover");

    }
    public static Admin getInstance(){
        if(instance==null)
            instance=new Admin();
        return instance;
    }
}
