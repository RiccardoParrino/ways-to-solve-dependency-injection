package com.parrino.riccardo;

import java.io.IOException;

import org.espresso.framework.Espresso;

public class Main {
    public static void main(String[] args) throws IOException {
        var espresso = new Espresso(8080);

        Service service = new Service();

        espresso.get("/api/order/get",
                ProcessBuilder
                        .of((res, req) -> res)
                        .andThen(service.getGetOrders()));

        espresso.listen();
        // espresso.get("/api/order/getCheapest",
        // service.getGetOrderById()
        // .andThen(service.getGetOrderById()));
    }
}

class ProcessBuilder {

    public static org.espresso.framework.Process of(org.espresso.framework.Process process) {
        return process;
    }

}