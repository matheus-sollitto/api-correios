package com.api.correios.application.navigation;

public class Navigation {

    private Object request;
    private Object response;

    public Navigation(Object request) {
        this.request = request;
    }

    public <T> T getRequest(Class<T> clazz) {
        return clazz.cast(request);
    }

    public void setResponse(Object response) {
        this.response = response;
    }

    public Object getResponse() {
        return response;
    }
}
