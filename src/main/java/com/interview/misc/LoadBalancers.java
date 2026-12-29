package com.interview.misc;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

/**
 * A load balancer supporting add, remove and pick-a-random-server, all in O(1).
 * <p>
 * Servers are kept in a list (for random access by index) plus a map from server name to its list index.
 * Removal moves the last server into the freed slot, so the list never has holes, and updates its index.
 * Not thread-safe.
 */
public class LoadBalancers {

    private final List<String> servers = new ArrayList<>();
    private final Map<String, Integer> index = new HashMap<>();

    public void addServer(String name) {
        if (index.containsKey(name)) {
            return;
        }
        servers.add(name);
        index.put(name, servers.size() - 1);
    }

    public void removeServer(String name) {
        Integer pos = index.remove(name);
        if (pos == null) {
            throw new IllegalArgumentException("Unknown server " + name);
        }
        String last = servers.removeLast();
        if (pos < servers.size()) {
            servers.set(pos, last);
            index.put(last, pos);
        }
    }

    public String getRandom() {
        if (servers.isEmpty()) {
            throw new IllegalStateException("No servers available");
        }
        return servers.get(ThreadLocalRandom.current().nextInt(servers.size()));
    }

    public static void main(String[] args) {
        LoadBalancers lb = new LoadBalancers();
        for (String name : List.of("1", "2", "3", "4", "5")) {
            lb.addServer(name);
        }
        for (int i = 0; i < 4; i++) {
            System.out.print(lb.getRandom() + " ");
        }
        System.out.println();

        lb.removeServer("3");
        lb.removeServer("5"); // was moved into the slot of "3"
        lb.removeServer("1");
        for (int i = 0; i < 4; i++) {
            System.out.print(lb.getRandom() + " ");
        }
        System.out.println();
    }
}
