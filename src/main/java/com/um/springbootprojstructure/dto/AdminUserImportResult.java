package com.um.springbootprojstructure.dto;

import java.util.ArrayList;
import java.util.List;

public class AdminUserImportResult {

    private int totalRecords;
    private int imported;
    private int skipped;
    private int rejected;

    private List<RecordIssue> skippedRecords = new ArrayList<>();
    private List<RecordIssue> rejectedRecords = new ArrayList<>();

    public int getTotalRecords() { return totalRecords; }
    public void setTotalRecords(int totalRecords) { this.totalRecords = totalRecords; }

    public int getImported() { return imported; }
    public void setImported(int imported) { this.imported = imported; }

    public int getSkipped() { return skipped; }
    public void setSkipped(int skipped) { this.skipped = skipped; }

    public int getRejected() { return rejected; }
    public void setRejected(int rejected) { this.rejected = rejected; }

    public List<RecordIssue> getSkippedRecords() { return skippedRecords; }
    public void setSkippedRecords(List<RecordIssue> skippedRecords) { this.skippedRecords = skippedRecords; }

    public List<RecordIssue> getRejectedRecords() { return rejectedRecords; }
    public void setRejectedRecords(List<RecordIssue> rejectedRecords) { this.rejectedRecords = rejectedRecords; }

    public void addSkipped(int index, String email, String reason) {
        skipped++;
        skippedRecords.add(new RecordIssue(index, email, reason));
    }

    public void addRejected(int index, String email, String reason) {
        rejected++;
        rejectedRecords.add(new RecordIssue(index, email, reason));
    }

    public void addImported() { imported++; }

    public static class RecordIssue {
        private int index;      // 1-based index in file
        private String email;
        private String reason;

        public RecordIssue() {}

        public RecordIssue(int index, String email, String reason) {
            this.index = index;
            this.email = email;
            this.reason = reason;
        }

        public int getIndex() { return index; }
        public void setIndex(int index) { this.index = index; }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }

        public String getReason() { return reason; }
        public void setReason(String reason) { this.reason = reason; }
    }
}
