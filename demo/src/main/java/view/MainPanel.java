//package view;
//
//import controller.*;
//import model.BroadcastFormat;
//import model.BroadcastQuality;
//import model.Category;
//
//import java.text.ParseException;
//import java.time.Duration;
//import java.util.Date;
//import java.util.Scanner;
//
//public class MainPanel {
//    static Scanner input=new Scanner(System.in);
//    public  static void start() {
//        System.out.println("Admin or User or End?");
//        String type=input.nextLine();
//        if(type.equals("Admin")) {
//            AdminPanel.login();
//            start();
//        }
//        else if(type.equals("User")){
//            System.out.println("You can Signup or Login:\n" + "Enter one of these commands:\n"
//                    + "Signup - [username] - [password] - [name] - [lastname] - [email] -[phone number] - [profile picture link]\n"
//                    + "Login - [username] - [password]");
//
//            String command = input.nextLine();
//            String[] words = command.split(" - ");
//            if (words[0].equals("Signup")) {
//                Long userId;
//                userId = UserPanel.signup(words[1], words[2], words[3], words[4], words[5], words[6], words[7]);
//                System.out.println("Now you should choose your favorite categories!\n" + "The existing list is:\n" +
//                        "NEW,GAME,MUSIC,LIVE,SOCIETY,HISTORY\n" + "Remember you are only allowed to choose at least four categories!\n" +
//                        "[favourite categories separated with (-)]");
//                String categoriesCommand = input.nextLine();
//                String[] favoriteCategories = categoriesCommand.split(" - ");
//                UserPanel.chooseCategory(String.valueOf(userId), favoriteCategories);
//                System.out.println("Favorite categories are chosen!");
//                start();
//            }
//            else if (words[0].equals("Login"))
//            {
//                boolean canLogin=UserPanel.login(words[1], words[2]);
//                if(canLogin){
//                    while (true) {
//                        UserPanel.userMenu();
//                        String loginMenuCommands = input.nextLine();
//                        String[] channelManagementWors = loginMenuCommands.split(" - ");
//                        if (loginMenuCommands.equals("GetSuggestions")) {
//                            System.out.println(UserController.showSuggestedContents(words[1]));
//                        } else if (channelManagementWors[0].equals("Search")) {
//                            System.out.println(UserController.searchContents(words[1], channelManagementWors[1]));
//                            UserPanel.searchMenu();
//                            String searchMenuCommands = input.nextLine();
//                            String[] searchCommandWords = searchMenuCommands.split(" - ");
//                            if (searchCommandWords[0].equals("AddToPlaylist")) {
//                                String userType = UserController.normalOrPremium(words[1]);
//                                if (userType.equals("normal")) {
//                                    boolean isOk = NormalUserController.getInstance().addContentToPlaylist(words[1], Long.parseLong(searchCommandWords[1]), Long.parseLong(searchCommandWords[2]));
//                                    if (isOk)
//                                        System.out.println("Adding was successful");
//                                    else
//                                        System.out.println("Adding failed!");
//                                } else if (userType.equals("premium")) {
//                                    boolean isOk = PremiumUserController.getInstance().addContentToPlaylist(words[1], Long.parseLong(searchCommandWords[1]), Long.parseLong(searchCommandWords[2]));
//                                    if (isOk)
//                                        System.out.println("Adding was successful");
//                                    else
//                                        System.out.println("Adding failed!");
//                                } else
//                                    System.out.println("Username is wrong!");
//                            } else if (searchCommandWords[0].equals("Play")) {
//                                String userType = UserController.normalOrPremium(words[1]);
//                                if (userType.equals("normal"))
//                                    System.out.println(NormalUserController.getInstance().playContent(words[1], Long.parseLong(searchCommandWords[1])));
//                                else if (userType.equals("premium"))
//                                    System.out.println(PremiumUserController.getInstance().playContent(words[1], Long.parseLong(searchCommandWords[1])));
//                                else
//                                    System.out.println("Username is wrong");
//                                UserPanel.playContentMenu();
//                                String playContentMenuCommands = input.nextLine();
//                                String[] playContentWords = playContentMenuCommands.split(" - ");
//                                switch (playContentWords[0]) {
//                                    case "Like" -> UserController.likeContent(words[1], Long.parseLong(playContentWords[1]));
//                                    case "AddComment" ->
//                                            UserController.commentContent(words[1], Long.parseLong(playContentWords[1]), playContentWords[2], new Date());
//                                    case "Report" ->
//                                            ReportController.getInstance().reportContent(words[1], Long.parseLong(playContentWords[1]), playContentWords[2],Long.parseLong(playContentWords[3]));
//                                }
//
//                            }
//                        } else if (channelManagementWors[0].equals("ShowChannels")) {
//                            System.out.println(ChannelController.getInstance().showChannels());
//                            UserPanel.channelMenu();
//                            String channelMenuCommands = input.nextLine();
//                            String[] channelWords = channelMenuCommands.split(" - ");
//                            if (channelWords[0].equals("ShowChannel"))
//                                System.out.println(ChannelController.getInstance().showChosenChannel(Long.parseLong(channelWords[1])));
//                            else if (channelWords[0].equals("Subscribe"))
//                                ChannelController.getInstance().subscribeChannel(words[1], Long.parseLong(channelWords[1]));
//                        } else if (channelManagementWors[0].equals("Library")) {
//                            UserPanel.library();
//                            String library = input.nextLine();
//                            String[] libraryWords = library.split(" - ");
//                            if (library.equals("ShowPlaylists")) {
//                                System.out.println(UserController.showPlaylists(words[1]));
//                                UserPanel.chooseAPlaylist();
//                                String playlist = input.nextLine();
//                                String[] playlistWords = playlist.split(" - ");
//                                System.out.println(UserController.showChosenPlaylist(words[1], Long.parseLong(playlistWords[1])));
//                            } else if (libraryWords[0].equals("CreatePlaylist")) {
//                                String userType = UserController.normalOrPremium(words[1]);
//                                if (userType.equals("normal")) {
//                                    boolean isOk = NormalUserController.getInstance().createPlaylist(libraryWords[1], words[1], libraryWords[2]);
//                                    if (isOk)
//                                        System.out.println("Creating was successful!");
//                                    else
//                                        System.out.println("Sorry! you hava to get Premium!");
//                                } else if (userType.equals("premium")) {
//                                    PremiumUserController.getInstance().createPlaylist(libraryWords[1], words[1], libraryWords[2]);
//                                    System.out.println("Creating was successful!");
//                                } else
//                                    System.out.println("Username is wrong!");
//                            } else if (library.equals("ShowSubscriptions")) {
//                                System.out.println(ChannelController.getInstance().showSubscription(words[1]));
//                            }
//
//                        } else if (loginMenuCommands.equals("AccountInfo")) {
//                            System.out.println(UserController.showAccountInfo(words[1]));
//                            UserPanel.AccountInfo();
//                            String accountInfoCommands = input.nextLine();
//                            String[] accountInfoWords = accountInfoCommands.split(" - ");
//                            if (accountInfoWords[0].equals("IncreaseCredit")) {
//                                UserController.increaseCredit(Long.parseLong(accountInfoWords[1]), words[1]);
//                                System.out.println("Your account is charged now!");
//                            } else if (accountInfoWords[0].equals("EditUserInfo")) {
//                                UserController.editAccountInfo(words[1], accountInfoWords[1], accountInfoWords[2]);
//                                System.out.println("Editing was successful!");
//                            } else if (accountInfoWords[0].equals("GetPremium")) {
//                                String userType = UserController.normalOrPremium(words[1]);
//                                if (userType.equals("normal")) {
//                                    boolean isOk = NormalUserController.getInstance().getPremium(words[1], accountInfoWords[1]);
//                                    if (isOk)
//                                        System.out.println("The operation was successful!");
//                                    else
//                                        System.out.println("Sorry! your credit may not be enough!");
//                                } else if (userType.equals("premium")) {
//                                    boolean isOk = PremiumUserController.getInstance().getPremium(words[1], accountInfoWords[1]);
//                                    if (isOk)
//                                        System.out.println("The operation was successful!");
//                                    else
//                                        System.out.println("Sorry! your credit may not be enough!");
//                                } else
//                                    System.out.println("The userName is wrong!");
//                            }
//                        } else if (loginMenuCommands.equals("ChannelManagement")) {
//                            UserPanel.ChannelManagement();
//                            String channelManagement = input.nextLine();
//                            String[] channelManagementWords = channelManagement.split(" - ");
//                            if (channelManagementWords[0].equals("CreateChannel")) {
//                                ChannelController.getInstance().createChannel(words[1], channelManagementWords[1], channelManagementWords[2], channelManagementWords[3]);
//                                System.out.println("Channel is created!");
//                            } else if (channelManagement.equals("ViewChannel"))
//                                System.out.println(ChannelController.getInstance().viewChannel(words[1]));
//                            else if (channelManagementWords[0].equals("Edit")) {
//                                ChannelController.getInstance().editChannelInfo(words[1], channelManagementWords[1], channelManagementWords[2]);
//                                System.out.println("Editing was successful!");
//                            } else if (channelManagementWords[0].equals("Publish")) {
//                                boolean isExclusive = false;
//                                Duration duration = Duration.ofHours(0);
//                                switch (channelManagementWords[1]) {
//                                    case "P" -> {
//                                        if (channelManagementWords[2].equals("Y"))
//                                            isExclusive = true;
//                                        ChannelController.getInstance().addPodcast(words[1], isExclusive, channelManagementWords[3], channelManagementWords[4], duration.plusSeconds(Integer.parseInt(channelManagementWords[5])), Category.valueOf(channelManagementWords[6]), channelManagementWords[7], channelManagementWords[8], channelManagementWords[9]);
//                                        System.out.println("Podcast is published!");
//                                    }
//                                    case "NV" -> {
//                                        if (channelManagementWords[2].equals("Y"))
//                                            isExclusive = true;
//                                        ChannelController.getInstance().addNormalVideo(words[1], isExclusive, channelManagementWords[3], channelManagementWords[4], duration.plusSeconds(Integer.parseInt(channelManagementWords[5])), Category.valueOf(channelManagementWords[6]), channelManagementWords[7], channelManagementWords[8], channelManagementWords[9], BroadcastFormat.valueOf(channelManagementWords[11]), BroadcastQuality.valueOf(channelManagementWords[10]));
//                                        System.out.println("Normal Video is published!");
//                                    }
//                                    case "SV" -> {
//                                        if (channelManagementWords[2].equals("Y"))
//                                            isExclusive = true;
//                                        boolean isOk = ChannelController.getInstance().addShortVideo(words[1], isExclusive, channelManagementWords[3], channelManagementWords[4], duration.plusSeconds(Integer.parseInt(channelManagementWords[5])), Category.valueOf(channelManagementWords[6]), channelManagementWords[7], channelManagementWords[8], channelManagementWords[9], channelManagementWords[10]);
//                                        if (isOk)
//                                            System.out.println("Hale Dadash! It was published");
//                                        if (!isOk)
//                                            System.out.println("baiad zir 30 sanieh bashe!");
//                                    }
//                                    case "LS" -> {
//                                        if (channelManagementWords[2].equals("Y"))
//                                            isExclusive = true;
//                                        String[] date = channelManagementWords[10].split("-");
//                                        ChannelController.getInstance().addLiveStream(words[1], isExclusive, channelManagementWords[3], channelManagementWords[4], duration.plusSeconds(Integer.parseInt(channelManagementWords[5])), Category.valueOf(channelManagementWords[6]), channelManagementWords[7], channelManagementWords[8], channelManagementWords[9], new Date(Integer.parseInt(date[0]) - 1900, Integer.parseInt(date[1]) - 1, Integer.parseInt(date[2])));
//                                        System.out.println("Publishing was successful!");
//                                    }
//                                }
//                            } else if (channelManagementWords[0].equals("CreatePlaylist")) {
//                                String userType = UserController.normalOrPremium(words[1]);
//                                if (userType.equals("normal"))
//                                {
//                                    NormalUserController.getInstance().createPlaylist(channelManagementWords[1], words[1], channelManagementWords[2]);
//                                }
//                                else if (userType.equals("premium"))
//                                {
//                                    PremiumUserController.getInstance().createPlaylist(channelManagementWors[1], words[1], channelManagementWors[2]);
//                                }
//                                System.out.println("Creating playlist was successful!");
//                            } else if (channelManagementWords[0].equals("AddToPlaylist")) {
//                                String userType = UserController.normalOrPremium(words[1]);
//                                if (userType.equals("normal"))
//                                    NormalUserController.getInstance().addContentToPlaylist(words[1], Long.parseLong(channelManagementWords[1]), Long.parseLong(channelManagementWords[2]));
//                                else if (userType.equals("premium"))
//                                    PremiumUserController.getInstance().addContentToPlaylist(words[1], Long.parseLong(channelManagementWords[1]), Long.parseLong(channelManagementWords[2]));
//                                System.out.println("Adding was successful!");
//                            } else if (channelManagementWords[0].equals("ShowChannelSubscribers"))
//                                System.out.println(ChannelController.getInstance().showChannelSubscribers(words[1]));
//                            else if (channelManagementWords[0].equals("ShowChannelContent"))
//                                System.out.println(ChannelController.getInstance().showChannelContent(words[1]));
//                        }
//                        else if(channelManagementWors[0].equals("Sort"))
//                            System.out.println(UserController.sortContents(channelManagementWors[1]));
//                        else if(channelManagementWors[0].equals("Filter")){
//                            if(channelManagementWors.length==2)
//                                System.out.println(UserController.filterContent(channelManagementWors[1]));
//                            else
//                                System.out.println(UserController.filterBy(" ",channelManagementWors[2]));
//                        }
//                        else if (channelManagementWors[0].equals("Logout"))
//                            start();
//
//                    }
//                }
//                else
//                {
//                    System.out.println("Sorry you are not allowed to login!");
//                    start();
//                }
//
//            }
//
//        }
//        else if(type.equals("End"))
//        {
//            System.out.println("Good Bye!");
//        }
//
//        }
//
//    }
