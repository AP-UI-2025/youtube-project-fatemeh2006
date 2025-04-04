package view;

import controller.*;

import java.util.Date;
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
                while (true){
                    UserPanel.userMenu();
                    String loginMenuCommands=input.nextLine();
                    String [] loginCommandWords=loginMenuCommands.split(" - ");
                    if(loginMenuCommands.equals("GetSuggestions")){
                        System.out.println(UserController.showSuggestedContents(words[1]));
                    }
                    else if(loginCommandWords[0].equals("Search")){
                        System.out.println(UserController.searchContents(words[1],loginCommandWords[1]));
                        UserPanel.searchMenu();
                        String searchMenuCommands=input.nextLine();
                        String [] searchCommandWords=searchMenuCommands.split(" - ");
                        if(searchCommandWords[0].equals("AddToPlaylist")){
                            String userType=UserController.normalOrPremium(words[1]);
                            if(userType.equals("normal")){
                                boolean isOk=NormalUserController.getInstance().addContentToPlaylist(words[1],Long.parseLong(searchCommandWords[1]),Long.parseLong(searchCommandWords[2]));
                                if(isOk)
                                    System.out.println("Adding was successful");
                                else
                                    System.out.println("Adding failed!");
                            }
                            else if(userType.equals("premium")){
                                boolean isOk= PremiumUserController.getInstance().addContentToPlaylist(words[1],Long.parseLong(searchCommandWords[1]),Long.parseLong(searchCommandWords[2]));
                                if(isOk)
                                    System.out.println("Adding was successful");
                                else
                                    System.out.println("Adding failed!");
                            }
                            else
                                System.out.println("Username is wrong!");
                        }
                        else if(searchCommandWords[0].equals("Play")){
                            String userType=UserController.normalOrPremium(words[1]);
                            if(userType.equals("normal"))
                                System.out.println(NormalUserController.getInstance().playContent(words[1],Long.parseLong(searchCommandWords[1])));
                            else if(userType.equals("premium"))
                                System.out.println(PremiumUserController.getInstance().playContent(words[1],Long.parseLong(searchCommandWords[1])));
                            else
                                System.out.println("Username is wrong");
                            UserPanel.playContentMenu();
                            String playContentMenuCommands=input.nextLine();
                            String [] playContentWords=playContentMenuCommands.split(" - ");
                            switch (playContentWords[0]) {
                                case "Like" ->
                                        UserController.likeContent(words[1], Long.parseLong(playContentWords[1]));
                                case "AddComment" ->
                                        UserController.commentContent(words[1], Long.parseLong(playContentWords[1]), playContentWords[2], new Date());
                                case "Report" ->
                                        ReportController.getInstance().reportContent(words[1], Long.parseLong(playContentWords[1]), playContentWords[2]);
                            }

                        }
                    }
                    else if(loginCommandWords[0].equals("ShowChannels")){
                        System.out.println(ChannelController.getInstance().showChannels());
                        UserPanel.channelMenu();
                        String channelMenuCommands=input.nextLine();
                        String [] channelWords=channelMenuCommands.split(" - ");
                        if(channelWords[0].equals("ShowChannel"))
                            System.out.println(ChannelController.getInstance().showChosenChannel(Long.parseLong(channelWords[1])));
                        else if(channelWords[0].equals("Subscribe"))
                            ChannelController.getInstance().subscribeChannel(words[1],Long.parseLong(channelWords[1]));
                    }
                    else if(loginCommandWords[0].equals("Library")){
                        UserPanel.library();
                        String library=input.nextLine();
                        String []libraryWords=library.split(" - ");
                        if(library.equals("ShowPlaylists")){
                            System.out.println(UserController.showPlaylists(words[1]));
                            UserPanel.chooseAPlaylist();
                            String playlist=input.nextLine();
                            String[]playlistWords=playlist.split(" - ");
                            System.out.println(UserController.showChosenPlaylist(words[1],Long.parseLong(playlistWords[1])));
                        }
                        else if(libraryWords[0].equals("CreatePlaylist")){
                            String userType=UserController.normalOrPremium(words[1]);
                            if(userType.equals("normal")){
                                boolean isOk= NormalUserController.getInstance().createPlaylist(libraryWords[1],words[1],libraryWords[2]);
                                if(isOk)
                                    System.out.println("Creating was successful!");
                                else
                                    System.out.println("Sorry! you hava to get Premium!");
                            }
                            else if(userType.equals("premium"))
                            {
                                PremiumUserController.getInstance().createPlaylist(libraryWords[1],words[1],libraryWords[2]);
                                System.out.println("Creating was successful!");
                            }
                            else
                                System.out.println("Username is wrong!");
                        }
                        else if(library.equals("ShowSubscriptions")){
                            System.out.println(ChannelController.getInstance().showSubscription(words[1]));
                        }

                    }
                    else if(loginMenuCommands.equals("AccountInfo")){
                            System.out.println(UserController.showAccountInfo(words[1]));
                            UserPanel.AccountInfo();
                            String accountInfoCommands=input.nextLine();
                            String []accountInfoWords=accountInfoCommands.split(" - ");
                            if(accountInfoWords[0].equals("IncreaseCredit")){
                                UserController.increaseCredit(Long.parseLong(accountInfoWords[1]),words[1]);
                                System.out.println("Your account is charged now!");
                            }
                            else if(accountInfoWords[0].equals("EditUserInfo"))
                            {
                                UserController.editAccountInfo(words[1],loginCommandWords[1],loginCommandWords[2]);
                                System.out.println("Editing was successful!");
                            }
                            else if(accountInfoWords[0].equals("GetPremium")){
                                String userType=UserController.normalOrPremium(words[1]);
                                if(userType.equals("normal")){
                                    boolean isOk=NormalUserController.getInstance().getPremium(words[1],accountInfoWords[1]);
                                    if(isOk)
                                        System.out.println("The operation was successful!");
                                    else
                                        System.out.println("Sorry! your credit may not be enough!");
                                }
                                else if (userType.equals("premium")) {
                                    boolean isOk=PremiumUserController.getInstance().getPremium(words[1],accountInfoWords[1]);
                                    if(isOk)
                                        System.out.println("The operation was successful!");
                                    else
                                        System.out.println("Sorry! your credit may not be enough!");
                                }
                                else
                                    System.out.println("The userName is wrong!");
                            }
                    }
                    else if(loginMenuCommands.equals("ChannelManagement")){

                    }
                    else if(loginCommandWords[0].equals("Logout"))
                        break;

                }


        }



    }
