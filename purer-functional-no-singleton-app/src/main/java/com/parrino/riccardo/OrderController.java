package com.parrino.riccardo;

import org.espresso.framework.Process;
import org.espresso.framework.model.HttpRequest;
import org.espresso.framework.model.HttpResponse;

class CreateOrderController implements Process {

    @Override
    public HttpResponse start(HttpResponse httpResponse, HttpRequest httpRequest) {
        System.out.println("CreateOrderController");
        new CreateOrderService().start(httpResponse, httpRequest);
        return httpResponse;
    }

}

class ReadOrderController implements Process {

    @Override
    public HttpResponse start(HttpResponse httpResponse, HttpRequest httpRequest) {
        System.out.println("ReadOrderController");
        new ReadOrderService().start(httpResponse, httpRequest);
        return httpResponse;
    }

}