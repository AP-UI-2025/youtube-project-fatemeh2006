import model.Admin;
import view.MainPanel;

public class Main {
    public static void main(String[] args){
        Admin.getInstance();
        MainPanel.start();

    }
}