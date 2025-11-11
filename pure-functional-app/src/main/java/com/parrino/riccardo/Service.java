package com.parrino.riccardo;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;

@Getter
public class Service {

    private Repository repository;

    public Service() {
        repository = Repository.getInstance();
    }

    private org.espresso.framework.Process getOrders = (res, req) -> res;

    public org.espresso.framework.Process getOrdersById = (res, req) -> {
        Configuration mongoDbConnection = Configuration.MongoDBConnection;
        Configuration mongoDbUser = Configuration.MongoDBUser;
        Configuration monogDbPassword = Configuration.MongoDBPassword;

        List<Configuration> configurations = new ArrayList<>();
        configurations.add(mongoDbConnection);
        configurations.add(mongoDbUser);
        configurations.add(monogDbPassword);
        List<Order> orders = repository.getOrdersQuery.apply(configurations);
        res.setBody(orders);
        return res;
    };

}
