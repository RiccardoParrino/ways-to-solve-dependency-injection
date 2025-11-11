package com.parrino.riccardo;

public enum Configuration {

    MongoDBConnection("mongo-db-url-connection"),
    MongoDBUser("mongo-db-user"),
    MongoDBPassword("mongo-db-password"),
    NumberOfThread("number-of-thread");

    private String value;

    private Configuration(String value) {
        this.value = value;
    }

    public String getValue() {
        return this.value;
    }

}
