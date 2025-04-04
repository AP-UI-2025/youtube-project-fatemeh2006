package model;

import java.time.Duration;
import java.util.Date;
import java.util.ArrayList;
import java.time.Duration;

abstract public class Content {
    private final Long contentId;
    private String contentName;
    private boolean isExclusive;
    private String contentCaption;
    private Duration duration;
    private int viewCount;
    private int likeCount;
    private Date publishDate;
    private Category contentCategory;
    private String contentLink;
    private String contentCover;
    private ArrayList <Comment> comments = new ArrayList <>();
    private static int contentCounter;
    public Content(String contentName,boolean isExclusive,String contentCaption,Duration duration,Date publishDate,Category contentCategory,String contentLink,String contentCover){
        this.contentName=contentName;
        this.isExclusive=isExclusive;
        this.contentCaption=contentCaption;
        this.duration=duration;
        this.publishDate=publishDate;
        this.contentCategory=contentCategory;
        this.contentLink=contentLink;
        this.contentCover=contentCover;
        final String contentCode="10";
        contentCounter++;
        String stringContentId=contentCode+contentCounter;
        this.contentId= (long) Integer.parseInt(stringContentId);
    }
    public long getContentId() {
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

     public Duration getDuration() {
         return duration;
     }

     public void setDuration(Duration duration) {
         this.duration = duration;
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
