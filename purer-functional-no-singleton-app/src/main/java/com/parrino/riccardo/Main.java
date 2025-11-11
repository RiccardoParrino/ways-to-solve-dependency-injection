package com.parrino.riccardo;

import java.io.IOException;

import org.espresso.framework.Espresso;

public class Main {
    public static void main(String[] args) throws IOException {
        var espresso = new Espresso(8080);

        espresso.get("/api/order/create", new CreateOrderController());
        espresso.get("/api/order/get", new ReadOrderController());

        espresso.listen();
    }
}