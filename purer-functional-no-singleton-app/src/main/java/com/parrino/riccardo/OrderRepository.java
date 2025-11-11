package com.parrino.riccardo;

import org.espresso.framework.Process;
import org.espresso.framework.model.HttpRequest;
import org.espresso.framework.model.HttpResponse;

class CreateOrderRepository implements Process {

    @Override
    public HttpResponse start(HttpResponse httpResponse, HttpRequest httpRequest) {
        System.out.println("CreateOrderRepository");
        return httpResponse;
    }

}

class ReadOrderRepository implements Process {

    @Override
    public HttpResponse start(HttpResponse httpResponse, HttpRequest httpRequest) {
        System.out.println("ReadOrderRepository");
        return httpResponse;
    }

}