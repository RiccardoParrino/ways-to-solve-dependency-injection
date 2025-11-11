package com.parrino.riccardo;

import org.espresso.framework.Process;
import org.espresso.framework.model.HttpRequest;
import org.espresso.framework.model.HttpResponse;

class CreateOrderService implements Process {

    @Override
    public HttpResponse start(HttpResponse httpResponse, HttpRequest httpRequest) {
        System.out.println("CreateOrderService");
        new CreateOrderRepository().start(httpResponse, httpRequest);
        return httpResponse;
    }

}

class ReadOrderService implements Process {

    @Override
    public HttpResponse start(HttpResponse httpResponse, HttpRequest httpRequest) {
        System.out.println("ReadOrderService");
        new ReadOrderRepository().start(httpResponse, httpRequest);
        return httpResponse;
    }

}