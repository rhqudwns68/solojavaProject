package dto;

import java.sql.Timestamp;

public class FileDTO {

    private int fno;
    private String orgName;
    private String savedName;
    private long fileSize;
    private Timestamp regdate;

    public FileDTO() {}

    public FileDTO(int fno, String orgName, String savedName, long fileSize, Timestamp regdate) {
        this.fno = fno;
        this.orgName = orgName;
        this.savedName = savedName;
        this.fileSize = fileSize;
        this.regdate = regdate;
    }

    public int getFno() {
        return fno;
    }

    public void setFno(int fno) {
        this.fno = fno;
    }

    public String getOrgName() {
        return orgName;
    }

    public void setOrgName(String orgName) {
        this.orgName = orgName;
    }

    public String getSavedName() {
        return savedName;
    }

    public void setSavedName(String savedName) {
        this.savedName = savedName;
    }

    public long getFileSize() {
        return fileSize;
    }

    public void setFileSize(long fileSize) {
        this.fileSize = fileSize;
    }

    public Timestamp getRegdate() {
        return regdate;
    }

    public void setRegdate(Timestamp regdate) {
        this.regdate = regdate;
    }
}
