package model;

public class Admin extends Account{
    private static Admin instance;
    private Admin(){
        super("Admin56","saieH1356","Fatemeh","Aflaki","aflaki.f.f@gmail.com","09131111111","aaa");

    }
    public static Admin getInstance(){
        if(instance==null)
            instance=new Admin();
        return instance;
    }
}
