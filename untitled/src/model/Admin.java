package model;

public class Admin extends Account{
    private static Admin instance;
    private Admin(){

    }
    public static Admin getInstance(){
        if(instance==null)
            instance=new Admin();
        return instance;
    }
}
