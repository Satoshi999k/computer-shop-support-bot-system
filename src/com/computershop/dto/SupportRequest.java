package com.computershop.dto;

public class SupportRequest {
    public final String id;
    public final String user;
    public final String category; // Hardware, Software, Sales, Repair
    public final String text;
    public int priority = 3; // 1=high,2=medium,3=low
    public boolean handled = false;
    public String assignment = "";
    public String result = "";

    public SupportRequest(String id, String user, String category, String text) {
        this.id = id; this.user = user; this.category = category; this.text = text;
    }

    public String summary() {
        return String.format("id=%s user=%s category=%s priority=%d handled=%s assignment=%s result=%s",
                id, user, category, priority, handled, assignment, result);
    }
}
