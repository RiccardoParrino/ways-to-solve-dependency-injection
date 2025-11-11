package com.parrino.riccardo;

import java.util.List;
import java.util.function.Function;

public class Repository {

    private static Repository repository = null;

    private Repository() {
    }

    public static Repository getInstance() {
        if (repository == null) {
            repository = new Repository();
        }
        return repository;
    }

    public Function<List<Configuration>, List<Order>> getOrdersQuery = (configurations) -> {
        return List.of(new Order(), new Order());
    };

}
