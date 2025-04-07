package view;

import controller.AdminController;

import java.util.Scanner;

public class AdminPanel {
    static Scanner input=new Scanner(System.in);
    public static void login(){
        System.out.println("To login:  ,enter: Login - [username] - [password] ");
        String command=input.nextLine();
        String [] words=command.split(" - ");
        boolean canLogin=AdminController.getInstance().login(words[1],words[2]);
        if(canLogin){
            System.out.println("Welcome Mr/Ms.Admin");
            while (true){
                System.out.println("""
                        This is command list: \
                        
                        To see account info : AccountInfo\
                        
                         To see the most popular channel: ViewPopularChannels\
                        
                         To see the most popular content: ViewPopularContents\
                        
                         To see users: Users\
                        
                         To see contents: Contents\
                        
                         To see channels: Channel\
                        
                         To see reports: Reports\
                        
                         To block a user and remove reported content: BlockUser - [Report ID]\
                        
                         To unban user: UnbanUser - [User ID]\
                        
                         To logout: Logout""");
                String newCommand=input.nextLine();
                String [] newCommandWords=newCommand.split(" - ");
                if(newCommand.equals("Logout"))
                    break;
                else if(newCommand.equals("AccountInfo"))
                    System.out.println(AdminController.getInstance().accountInfo());
                else if(newCommand.equals("ViewPopularChannels"))
                    System.out.println(AdminController.getInstance().viewPopularChannels());
                else if(newCommand.equals("ViewPopularContents"))
                    System.out.println(AdminController.getInstance().ViewPopularContents());
                else if(newCommand.equals("Users"))
                    System.out.println(AdminController.getInstance().showAllUsers());
                else if(newCommand.equals("Contents"))
                    System.out.println(AdminController.getInstance().showAllContents());
                else if(newCommand.equals("Channels"))
                    System.out.println(AdminController.getInstance().showAllChannels());
                else if(newCommand.equals("Reports"))
                    System.out.println(AdminController.getInstance().showAllReports());
                else if(newCommandWords[0].equals("BlockUser")){
                    AdminController.getInstance().blockUser(Long.parseLong(newCommandWords[1]));
                    System.out.println("It is done!");
                }
                else if(newCommandWords[0].equals("UnbanUser"))
                {
                    AdminController.getInstance().unblockUser(Long.parseLong(newCommandWords[1]));
                    System.out.println("It is done!");
                }
            }
        }
        else
            System.out.println("Sorry! Your userName or passWord is Wrong!");

    }

}
