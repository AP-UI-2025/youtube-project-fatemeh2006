package model;

public class Report {
    private User reporter;
    private Long reportedContentId;
    private Long reportedUserId;
    private String reportCaption;
    private final Long reportId;
    private static int reportCounter;


    public Report(User reporter,Long reportedContentId,String reportCaption){
        this.reporter=reporter;
        this.reportedContentId=reportedContentId;
        this.reportCaption=reportCaption;
        final String reportCode="70";
        reportCounter++;
        String stringReportId=reportCode+reportCounter;
        this.reportId= (long) Integer.parseInt(stringReportId);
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
    ;

    public Long getReportId() {
        return reportId;
    }
}
