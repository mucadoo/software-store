package controller;

import javax.servlet.http.HttpServletRequest;

public interface ControllerInterface {
    enum ReturnType {FORWARD, REDIRECT, PRINT}
    void init(HttpServletRequest request);
    void execute();
    String getReturnPage();
    ReturnType getReturnType();
}
