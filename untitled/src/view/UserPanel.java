package view;

import controller.UserController;
import model.Category;

import java.util.Scanner;
abstract public class UserPanel {
    static Scanner input=new Scanner(System.in);


    public static  Long  signup(String userName,String password,String firstName,String lastName,String email,String phoneNumber,String profileCover){
        boolean canRegister= UserController.canRegister(userName);
        if(!canRegister){
            System.out.println("Sorry! This Username is already taken! Please enter the command with a new username: ");
            String command=input.nextLine();
            String [] words=command.split(" - ");
            signup(words[1],words[2],words[3],words[4],words[5],words[6],words[7]);
        }
        else{
            boolean acceptableEmail=UserController.acceptableEmail(email);
            if(!acceptableEmail){
                System.out.println("Sorry! This email is not acceptable! Please enter the command with an acceptable email format: ");
                String command=input.nextLine();
                String [] words=command.split(" - ");
                signup(words[1],words[2],words[3],words[4],words[5],words[6],words[7]);
            }
            else{
                boolean acceptablePhoneNumber=UserController.acceptablePhoneNumber(phoneNumber);
                        if(!acceptablePhoneNumber){
                            System.out.println("Sorry! This phoneNumber is not acceptable! Please enter the command with an acceptable phoneNumber format: ");
                            String command=input.nextLine();
                            String [] words=command.split(" - ");
                            signup(words[1],words[2],words[3],words[4],words[5],words[6],words[7]);
                        }
                        else{;
                            System.out.println("You could signup!");
                            return UserController.registration(userName,password,firstName,lastName,email,phoneNumber,profileCover);
                        }
            }
        }
        return 0L;
    }
    public static void chooseCategory(Long userId,String[] category){
        if(category.length==1)
            UserController.chooseCategory(userId, Category.valueOf(category[0]));
        else if(category.length==2)
            UserController.chooseCategory(userId,Category.valueOf(category[0]),Category.valueOf(category[1]));
        else if(category.length==3)
            UserController.chooseCategory(userId,Category.valueOf(category[0]),Category.valueOf(category[1]),Category.valueOf(category[2]));
        else if(category.length==4)
            UserController.chooseCategory(userId,Category.valueOf(category[0]),Category.valueOf(category[1]),Category.valueOf(category[2]),Category.valueOf(category[3]));
        else if(category.length>=5){
            System.out.println("Sorry! I told you at least four category should be chosen!");
            System.out.println("Please enter them again: ");
            String categoriesCommand=input.nextLine();
            String [] favoriteCategories=categoriesCommand.split(" - ");
            chooseCategory(userId,favoriteCategories);
        }

    }
    public static void login(String username,String password){
        boolean canLogin=UserController.login(username,password);
        if(!canLogin)
            System.out.println("Sorry! username or password is wrong!");
        else
            System.out.println("You could login!");
    }
    public static void userMenu(){
        System.out.println("This is the command list:\n"+"To see account info: "+"AccountInfo"
                +"\nTo edit account info (choose [N] to edit name and choose [P] to edit password): "+"EditUserInfo - N|P - [new name OR password]"
                +"\nTo log out: "+"Logout");

    }


}
