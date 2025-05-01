package controller;

import model.*;

import java.text.SimpleDateFormat;
import java.util.ArrayList;

public class AdminController {
    private static AdminController instance;

    private AdminController(){

    }
    public static AdminController getInstance() {
        if (instance == null)
            instance = new AdminController();
        return instance;
    }


    public boolean login(String userName,String password){
        return userName.equals("Admin56") && password.equals("saieH1356");
    }


    public StringBuilder accountInfo(){
        StringBuilder accountInfo=new StringBuilder();
        accountInfo.append("Phone number: ").append(Admin.getInstance().getPhoneNumber()).append("\nEmail: ").append(Admin.getInstance().getEmail())
                .append("\nFull name: ").append(Admin.getInstance().getFirstName()).append(Admin.getInstance().getLastName());
        return accountInfo;
    }


    public StringBuilder viewPopularChannels(){
        int i=1;
        StringBuilder popularChannels=new StringBuilder("Most popular channel: ");
        Channel Channel = null;
        int channelMembers=-1;
        for (User user: Database.getInstance().getAllUsers()){
            if(user.getUserChannel().getFollowers().size()>channelMembers){
                Channel=user.getUserChannel();
                channelMembers=user.getUserChannel().getFollowers().size();
            }
        }
        if(Channel!=null)
            popularChannels.append("\n").append("Channel Id: ").append(Channel.getChannelId()).append(" _Channel Name: ").append(Channel.getChannelName());

        return popularChannels;
    }


    public StringBuilder ViewPopularContents(){
        int i=1;
        StringBuilder popularContents=new StringBuilder("Most popular contents: ");
        Content Content=null;
        int likeCount=-1;
        for (Content content:Database.getInstance().getAllContents()){
            if(content.getLikeCount()>likeCount){
                likeCount=content.getLikeCount();
                Content=content;
            }
        }
        if(Content!=null)
            popularContents.append("\nContent Id: ").append(Content.getContentId()).append(" - Content name: ").append(Content.getContentName());
        return popularContents;
    }


    public ArrayList<User> showAllUsers(){

        ArrayList<User> allUsers = new ArrayList<>();

        for (User user:Database.getInstance().getAllUsers()){
            allUsers.add(user);
        }
        return allUsers;
    }

    public ArrayList<Content> showAllContents(){

        ArrayList<Content> allContents=new ArrayList<>();

        for(Content content:Database.getInstance().getAllContents()){

            allContents.add(content);
//                int i=1;
//                SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//                StringBuilder contentInfo = new StringBuilder();
//                contentInfo.append("\nID: ").append(content.getContentId()).append("\nName: ").append(content.getContentName()).append("Caption:\n").append(content.getContentCaption()).append("\nDuration: ")
//                        .append( String.format("%02d:%02d:%02d", content.getDuration().toHours(), content.getDuration().toMinutes()%60, content.getDuration().toSeconds()%60))
//                        .append("\nView count: ").append(content.getViewCount()).append("-Like count: ").append(content.getLikeCount())
//                        .append("\nCategory: ").append(content.getContentCategory().name())
//                        .append("\nlink: ").append(content.getContentLink()).append("\nCover: ").append(content.getContentCover())
//                        .append("\nPublish date: ").append(formatter.format(content.getPublishDate()));
//                if(content.getComments()!=null){
//                    for(Comment y:content.getComments()){
//                        contentInfo.append("\n").append(i).append("_").append("commenter: ").append(y.getCommenterUserName()).append("\ncomment text: ").append(y.getText()).append("\nComment Date: ").append(formatter.format(y.getCommentDate()));
//                        i++;
//                    }
//                }
//                if(content instanceof Video){
//                    contentInfo.append("\nVideo subtitle: ").append(((Video) content).getVideoSubtitle());
//                    if(content instanceof ShortVideo)
//                        contentInfo.append("\nSource name: ").append(((ShortVideo) content).getSourceName());
//                    else if(content instanceof NormalVideo)
//                        contentInfo.append("\nFormat: ").append(((NormalVideo) content).getBroadcastFormat().name()).append(" -Quality: ").append(((NormalVideo) content).getBroadcastQuality());
//                    else if(content instanceof LiveStream)
//                        contentInfo.append("\nOnline Viewers: ").append(((LiveStream) content).getOnlineViewer()).append("\nRelease Date : ").append(formatter.format(((LiveStream) content).getReleaseDate()));
//                }
//                else if(content instanceof Podcast){
//                    contentInfo.append("\nPodcast owner username: ").append(((Podcast) content).getPodcastOwnerUserName());
//                }
//                allContents.append(contentInfo);
            }
        return allContents;
    }


    public ArrayList<Channel> showAllChannels(){

        ArrayList<Channel> allChannel=new ArrayList<>();

        for (User user:Database.getInstance().getAllUsers()) {
            allChannel.add(user.getUserChannel());
        }
        return allChannel;
    }


    public ArrayList<Report> showAllReports(){

        ArrayList<Report> allReports=new ArrayList<>();

        for(Report report:Database.getInstance().getAllReports()){

            allReports.add(report);
//            allReports.append("\nReport id: ").append(report.getReportId()).append("\nReporter: ").append(report.getReporter().getUserName())
//                    .append("\nReport text: ").append(report.getReportCaption())
//                    .append("\nReported content id: ").append(report.getReportedContentId());
        }
        return allReports;
    }


    public void blockUser(Long reportId){
        Report deletedReport = null;
        Content deletedContent=null;
        for (Report report:Database.getInstance().getAllReports()){
            if(report.getReportId().equals(reportId))
            {
                deletedReport=report;
                for (User user: Database.getInstance().getAllUsers()){
                    if(user.getUserId().equals(deletedReport.getReportedUserId()))
                        user.setIsBaned(true);
                }
                for (Content content:Database.getInstance().getAllContents()){
                    if(content.getContentId()==deletedReport.getReportedContentId())
                        deletedContent=content;
                }
            }
        }
        Database.getInstance().getAllReports().remove(deletedReport);
        Database.getInstance().getAllContents().remove(deletedContent);
    }


    public void unblockUser(Long UserId){
        for (User user:Database.getInstance().getAllUsers()){
            if(user.getUserId().equals(UserId))
                user.setIsBaned(false);
        }
    }
}
