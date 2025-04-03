package view;

import controller.UserController;

import java.util.Scanner;

public class MainPanel {
    static Scanner input=new Scanner(System.in);
    public  static void start(){
        System.out.println("You can Signup or Login:\n"+"Enter one of these commands:\n"
        +"Signup - [username] - [password] - [name] - [lastname] - [email] -[phone number] - [profile picture link]\n"
        +"Login - [username] - [password]");

            String command=input.nextLine();
            String [] words=command.split(" - ");
            if(words[0].equals("Signup")){
                Long userId;
                userId=UserPanel.signup(words[1], words[2], words[3], words[4], words[5], words[6], words[7]);
                System.out.println("Now you should choose your favorite categories!\n" + "The existing list is:\n" +
                        "NEW,GAME,MUSIC,LIVE,SOCIETY,HISTORY\n" + "Remember you are only allowed to choose at least four categories!\n" +
                        "[favourite categories separated with (-)]");
                String categoriesCommand = input.nextLine();
                String[] favoriteCategories = categoriesCommand.split(" - ");
                UserPanel.chooseCategory(userId,favoriteCategories);
                System.out.println("Favorite categories are chosen!");
                start();
            }
            else if(words[0].equals("Login"))
                UserPanel.login(words[1],words[2]);
        }


    }
