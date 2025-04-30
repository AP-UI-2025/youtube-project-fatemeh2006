//package view;
//
//import controller.UserController;
//import model.Category;
//
//import java.util.Scanner;
// public class UserPanel {
//    static Scanner input=new Scanner(System.in);
//
//
//    public static  Long  signup(String userName,String password,String firstName,String lastName,String email,String phoneNumber,String profileCover){
//        boolean canRegister= UserController.canRegister(userName);
//        if(!canRegister){
//            System.out.println("Sorry! This Username is already taken! Please enter the command with a new username: ");
//            String command=input.nextLine();
//            String [] words=command.split(" - ");
//            signup(words[1],words[2],words[3],words[4],words[5],words[6],words[7]);
//        }
//        else{
//            boolean acceptableEmail=UserController.acceptableEmail(email);
//            if(!acceptableEmail){
//                System.out.println("Sorry! This email is not acceptable! Please enter the command with an acceptable email format: ");
//                String command=input.nextLine();
//                String [] words=command.split(" - ");
//                signup(words[1],words[2],words[3],words[4],words[5],words[6],words[7]);
//            }
//            else{
//                boolean acceptablePhoneNumber=UserController.acceptablePhoneNumber(phoneNumber);
//                        if(!acceptablePhoneNumber){
//                            System.out.println("Sorry! This phoneNumber is not acceptable! Please enter the command with an acceptable phoneNumber format: ");
//                            String command=input.nextLine();
//                            String [] words=command.split(" - ");
//                            signup(words[1],words[2],words[3],words[4],words[5],words[6],words[7]);
//                        }
//                        else{;
//                            System.out.println("You could signup!");
//                            return UserController.registration(userName,password,firstName,lastName,email,phoneNumber,profileCover);
//                        }
//            }
//        }
//        return 0L;
//    }
//    public static void chooseCategory(String userId,String[] category){
//        if(category.length==1)
//            UserController.chooseCategory(userId, Category.valueOf(category[0]));
//        else if(category.length==2)
//            UserController.chooseCategory(userId,Category.valueOf(category[0]),Category.valueOf(category[1]));
//        else if(category.length==3)
//            UserController.chooseCategory(userId,Category.valueOf(category[0]),Category.valueOf(category[1]),Category.valueOf(category[2]));
//        else if(category.length==4)
//            UserController.chooseCategory(userId,Category.valueOf(category[0]),Category.valueOf(category[1]),Category.valueOf(category[2]),Category.valueOf(category[3]));
//        else if(category.length>=5){
//            System.out.println("Sorry! I told you at least four category should be chosen!");
//            System.out.println("Please enter them again: ");
//            String categoriesCommand=input.nextLine();
//            String [] favoriteCategories=categoriesCommand.split(" - ");
//            chooseCategory(userId,favoriteCategories);
//        }
//
//    }
//    public static boolean login(String username,String password){
//        boolean canLogin=UserController.login(username,password);
//        if(!canLogin)
//            System.out.println("Sorry! username or password is wrong! or you are baned");
//        else
//            System.out.println("You could login!");
//        return canLogin;
//    }
//    public static void userMenu(){
//        System.out.println("This is options:"
//                +"\nTo see suggested content , enter : GetSuggestions"
//                +"\nTo search content      , enter : Search - [channel name OR content title]"
//                +"\nTo view channels       ,enter : ShowChannels"
//                +"\nTo access library       ,enter : Library"
//                +"\nTo see account info     ,enter : AccountInfo "
//                +"\nTo manage Channel       , enter : ChannelManagement"
//                +"\nTo sort contents:       ,enter :Sort - L|V "
//                +"\nTo filter contents:     ,enter: Filter - V|P or Filter - C|D - [filter by]"
//                +"\nTo logout               ,enter : Logout");
//    }
//    public static void searchMenu(){
//        System.out.println("To add a Content to playlist , enter: AddToPlaylist - [playlist ID] - [content ID]"
//        +"\nTo play content   , enter: Play - [content ID]");
//    }
//    public static void playContentMenu(){
//        System.out.println("To like a content  ,enter: Like - [content ID]"
//        +"\nTo comment   ,enter: AddComment - [content ID] - [comment]"
//        +"\nTo report     ,enter: Report - [content ID] - [explanation] - [content owner ID]");
//    }
//    public static void channelMenu(){
//        System.out.println("To see a channel  ,enter: ShowChannel - [Channel ID]"
//                +"\nTo subscribe a channel    , enter: Subscribe - [channel ID]");
//    }
//    public static void library(){
//        System.out.println("To see existing playlists  ,enter: ShowPlaylists"
//        +"\nTo create playlist   ,enter: CreatePlaylist - U|C - [playlist name](choose C to create in Channel and choose U to create in your panel!)"
//        +"\nTo see subscription: ,enter: ShowSubscriptions");
//    }
//    public static void chooseAPlaylist(){
//        System.out.println("To choose a special playlist  ,enter: Playlist -[Playlist ID]");
//    }
//    public static void AccountInfo(){
//        System.out.println("To increase account credit  ,enter: IncreaseCredit - [value]"
//                +"\nTo edit account info   ,enter: EditUserInfo - N|P - [new name OR password]"
//        +"\nTo get or renew premium subscription   ,enter: GetPremium - [package type]");
//    }
//    public static void ChannelManagement(){
//        System.out.println("To create your channel  ,enter: CreateChannel - [channel name] - [description] - [cover]"
//        +"\nTo see channel info  ,enter: ViewChannel"
//        +"\nTo edit channel ingo  ,enter: Edit - N|D - [new name OR description](probably you know but N :name D:description )"
//        +"\nTo add content to channel   ,enter: "
//                +"\n Publish - P - [Y|N] - [title] - [description] - [duration(seconds)] - [category](UPERCASE) - [content link] - [cover] - [podcaster](podcast)"
//                +"\nPublish - NV - [Y|N] - [title] - [description] - [duration(seconds)] - [category](UPERCASE) - [content link] - [cover] - [subtitle] - [quality](UPERCASE,LOW,MID,HIGH) - [format](normal video)"
//                +"\nPublish - SV - [Y|N] - [title] - [description] - [duration(seconds)] - [category](UPERCASE) - [content link] - [cover] - [subtitle] - [audio title](short video)"
//                +"\nPublish - LS - [Y|N] - [title] - [description] - [duration(seconds)] - [category](UPERCASE) - [content link] - [cover] - [subtitle] - [scheduled date(yyyy-MM-dd)](live stream)"
//        +"\nTo add playlist to channel  ,enter: CreatePlaylist - C - [playlist name] "
//                +"\nTo add content to playlist  ,enter: AddToPlaylist - [playlist ID] - [content ID]"
//        +"\nTo see channel subscribers ,enter: ShowChannelSubscribers"
//        +"\nTo see channel contents  ,enter: ShowChannelContent");
//    }
//
//
//}
