package com.um.springbootprojstructure.dto;

import java.util.ArrayList;
import java.util.List;

public class AdminUserMergeResult {

    private String sourcePublicRef;
    private String targetPublicRef;

    private boolean sourceDeactivated;
    private List<String> appliedChanges = new ArrayList<>();

    public String getSourcePublicRef() { return sourcePublicRef; }
    public void setSourcePublicRef(String sourcePublicRef) { this.sourcePublicRef = sourcePublicRef; }

    public String getTargetPublicRef() { return targetPublicRef; }
    public void setTargetPublicRef(String targetPublicRef) { this.targetPublicRef = targetPublicRef; }

    public boolean isSourceDeactivated() { return sourceDeactivated; }
    public void setSourceDeactivated(boolean sourceDeactivated) { this.sourceDeactivated = sourceDeactivated; }

    public List<String> getAppliedChanges() { return appliedChanges; }
    public void setAppliedChanges(List<String> appliedChanges) { this.appliedChanges = appliedChanges; }

    public void addChange(String change) { this.appliedChanges.add(change); }
}
