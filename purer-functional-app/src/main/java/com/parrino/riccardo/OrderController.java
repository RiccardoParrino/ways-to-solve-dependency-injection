package com.parrino.riccardo;

import org.espresso.framework.Process;
import org.espresso.framework.model.HttpRequest;
import org.espresso.framework.model.HttpResponse;

class CreateOrderController implements Process {

    private static CreateOrderController instance = null;

    private CreateOrderController() {
    }

    public static CreateOrderController getInstance() {
        if (instance == null) {
            instance = new CreateOrderController();
        }
        return instance;
    }

    @Override
    public HttpResponse start(HttpResponse httpResponse, HttpRequest httpRequest) {
        System.out.println("CreateOrderController");
        CreateOrderService.getInstance().start(httpResponse, httpRequest);
        return httpResponse;
    }

}

class ReadOrderController implements Process {

    private static ReadOrderController instance = null;

    private ReadOrderController() {
    }

    public static ReadOrderController getInstance() {
        if (instance == null) {
            instance = new ReadOrderController();
        }
        return instance;
    }

    @Override
    public HttpResponse start(HttpResponse httpResponse, HttpRequest httpRequest) {
        System.out.println("ReadOrderController");
        ReadOrderService.getInstance().start(httpResponse, httpRequest);
        return httpResponse;
    }

}