package com.parrino.riccardo;

import org.espresso.framework.Process;
import org.espresso.framework.model.HttpRequest;
import org.espresso.framework.model.HttpResponse;

class CreateOrderRepository implements Process {

    private static CreateOrderRepository instance = null;

    private CreateOrderRepository() {
    }

    public static CreateOrderRepository getInstance() {
        if (instance == null) {
            instance = new CreateOrderRepository();
        }
        return instance;
    }

    @Override
    public HttpResponse start(HttpResponse httpResponse, HttpRequest httpRequest) {
        System.out.println("CreateOrderRepository");
        return httpResponse;
    }

}

class ReadOrderRepository implements Process {

    private static ReadOrderRepository instance = null;

    private ReadOrderRepository() {
    }

    public static ReadOrderRepository getInstance() {
        if (instance == null) {
            instance = new ReadOrderRepository();
        }
        return instance;
    }

    @Override
    public HttpResponse start(HttpResponse httpResponse, HttpRequest httpRequest) {
        System.out.println("ReadOrderRepository");
        return httpResponse;
    }

}