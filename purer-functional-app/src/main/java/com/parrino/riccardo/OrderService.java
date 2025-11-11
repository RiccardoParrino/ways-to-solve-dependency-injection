package com.parrino.riccardo;

import org.espresso.framework.Process;
import org.espresso.framework.model.HttpRequest;
import org.espresso.framework.model.HttpResponse;

class CreateOrderService implements Process {

    private static CreateOrderService instance = null;

    private CreateOrderService() {
    }

    public static CreateOrderService getInstance() {
        if (instance == null) {
            instance = new CreateOrderService();
        }
        return instance;
    }

    @Override
    public HttpResponse start(HttpResponse httpResponse, HttpRequest httpRequest) {
        System.out.println("CreateOrderService");
        CreateOrderRepository.getInstance().start(httpResponse, httpRequest);
        return httpResponse;
    }

}

class ReadOrderService implements Process {

    private static ReadOrderService instance = null;

    private ReadOrderService() {
    }

    public static ReadOrderService getInstance() {
        if (instance == null) {
            instance = new ReadOrderService();
        }
        return instance;
    }

    @Override
    public HttpResponse start(HttpResponse httpResponse, HttpRequest httpRequest) {
        System.out.println("ReadOrderService");
        ReadOrderRepository.getInstance().start(httpResponse, httpRequest);
        return httpResponse;
    }

}