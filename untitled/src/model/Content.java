package model;

import java.util.Date;
import java.util.ArrayList;

abstract public class Content {
    private final int contentId;
    private String contentName;
    private boolean isExclusive;
    private String contentCaption;
    private Double broadcastTime;
    private int viewCount;
    private int likeCount;
    private Date publishDate;
    private Category contentCategory;
    private String contentLink;
    private String contentCover;
    private ArrayList <Comment> comments = new ArrayList <>();
    private static int contentCounter;
    private Content(){
        final String contentCode="10";
        contentCounter++;
        String stringContentId=contentCode+contentCounter;
        this.contentId=Integer.parseInt(stringContentId);
    }
    public int getContentId() {
        return contentId;
    }

     public String getContentName() {
         return contentName;
     }

     public void setContentName(String contentName) {
         this.contentName = contentName;
     }

     public boolean getIsExclusive() {
         return isExclusive;
     }

     public void setIsExclusive(boolean isExclusive) {
         this.isExclusive = isExclusive;
     }

     public String getContentCaption() {
         return contentCaption;
     }

     public void setContentCaption(String contentCaption) {
         this.contentCaption = contentCaption;
     }

     public Double getBroadcastTime() {
         return broadcastTime;
     }

     public void setBroadcastTime(Double broadcastTime) {
         this.broadcastTime = broadcastTime;
     }

     public int getViewCount() {
         return viewCount;
     }

     public void setViewCount(int viewCount) {
         this.viewCount = viewCount;
     }

     public int getLikeCount() {
         return likeCount;
     }

     public void setLikeCount(int likeCount) {
         this.likeCount = likeCount;
     }

     public Date getPublishDate() {
         return publishDate;
     }

     public void setPublishDate(Date publishDate) {
         this.publishDate = publishDate;
     }
     public Category getContentCategory(){
        return contentCategory;
     }

     public void setContentCategory(Category contentCategory) {
         this.contentCategory = contentCategory;
     }

     public String getContentLink() {
         return contentLink;
     }

     public void setContentLink(String contentLink) {
         this.contentLink = contentLink;
     }

     public String getContentCover() {
         return contentCover;
     }

     public void setContentCover(String contentCover) {
         this.contentCover = contentCover;
     }

     public ArrayList<Comment> getComments() {
         return comments;
     }

     public void setComments(ArrayList<Comment> comments) {
         this.comments = comments;
     }
 }
