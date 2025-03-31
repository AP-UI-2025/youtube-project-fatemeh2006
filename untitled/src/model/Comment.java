package model;

import java.util.Date;

public class Comment {
   private User commenter;
   private String text;
   private Date commentDate;

   public Comment(){

   }

   public User getCommenterUserName() {
      return commenter;
   }

   public void setCommenterUserName(User commenter) {
      this.commenter = commenter;
   }

   public String getText() {
      return text;
   }

   public void setText(String text) {
      this.text = text;
   }

   public Date getCommentDate() {
      return commentDate;
   }

   public void setCommentDate(Date commentDate) {
      this.commentDate = commentDate;
   }
}
