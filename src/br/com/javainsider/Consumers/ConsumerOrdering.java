package br.com.javainsider.Consumers;

import java.util.Comparator;

public class ConsumerOrdering implements Comparator<Consumers> {
    @Override
    public int compare(Consumers o1, Consumers o2) {
        return o1.getConsumerName().compareTo(o2.getConsumerName());
    }
}
