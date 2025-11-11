package org.espresso.framework.idea;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

class ConsumerList {

    private List<Consumer<String>> list = new ArrayList<>();

    public ConsumerList addConsumer(Consumer<String> consumer) {
        this.list.add(consumer);
        return this;
    }

    public List<Consumer<String>> getList() {
        return this.list;
    }

}

class Pipeline {

    private ConsumerList consumers = new ConsumerList();

    public void execute(String input) {
        List<Consumer<String>> consumersList = consumers.getList();
        Consumer<String> pipeline = consumersList
                .stream()
                .reduce(s -> {
                }, Consumer::andThen);

        pipeline.accept(input);
    }

    public ConsumerList getConsumers() {
        return this.consumers;
    }

}

class PipelineExample {

    public static void example() {
        Pipeline pipeline = new Pipeline();

        pipeline.getConsumers()
                .addConsumer(s -> {
                    System.out.println("first");
                }).addConsumer(s -> {
                    System.out.println("second");
                }).addConsumer(s -> {
                    System.out.println("third");
                });

        pipeline.execute("temp");
    }

}

public class Main {

}
