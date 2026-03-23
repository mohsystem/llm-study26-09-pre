package com.um.springbootprojstructure.dto;

public class LogoutResponse {

    private boolean loggedOut;

    public LogoutResponse() {}

    public LogoutResponse(boolean loggedOut) {
        this.loggedOut = loggedOut;
    }

    public boolean isLoggedOut() { return loggedOut; }
    public void setLoggedOut(boolean loggedOut) { this.loggedOut = loggedOut; }
}
