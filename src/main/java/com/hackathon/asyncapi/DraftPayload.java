package com.hackathon.asyncapi;

public class DraftPayload {
    private String caseId;
    private String fieldName;
    private String value;

    // getters & setters
    public String getCaseId() { return caseId; }
    public void setCaseId(String caseId) { this.caseId = caseId; }

    public String getFieldName() { return fieldName; }
    public void setFieldName(String fieldName) { this.fieldName = fieldName; }

    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }
}
