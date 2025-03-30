package model;

import java.util.Date;

public class Comment {
   private String commenterUserName;
   private String text;
   private Date commentDate;
   public Comment(){

   }

   public String getCommenterUserName() {
      return commenterUserName;
   }

   public void setCommenterUserName(String commenterUserName) {
      this.commenterUserName = commenterUserName;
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
