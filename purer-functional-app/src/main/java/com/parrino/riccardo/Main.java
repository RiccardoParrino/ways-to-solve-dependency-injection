package com.parrino.riccardo;

import java.io.IOException;

import org.espresso.framework.Espresso;

public class Main {
    public static void main(String[] args) throws IOException {
        var espresso = new Espresso(8080);

        espresso.get("/api/order/create", CreateOrderController.getInstance());
        espresso.get("/api/order/get", ReadOrderController.getInstance());

        espresso.listen();
    }
}