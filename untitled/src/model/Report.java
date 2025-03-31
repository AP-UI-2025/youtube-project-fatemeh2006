package model;

public class Report {
    private User reporter;
    private Long reportedContentId;
    private Long reportedUserId;
    private String reportCaption;

    public Report(){

    }

    public User getReporter() {
        return reporter;
    }

    public void setReporter(User reporter) {
        this.reporter = reporter;
    }

    public Long getReportedContentId() {
        return reportedContentId;
    }

    public void setReportedContentId(Long reportedContentId) {
        this.reportedContentId = reportedContentId;
    }

    public Long getReportedUserId() {
        return reportedUserId;
    }

    public void setReportedUserId(Long reportedUserId) {
        this.reportedUserId = reportedUserId;
    }

    public String getReportCaption() {
        return reportCaption;
    }

    public void setReportCaption(String reportCaption) {
        this.reportCaption = reportCaption;
    }
}
