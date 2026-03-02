package com.timotheus.matchmaking.redis;

import org.redisson.Redisson;
import org.redisson.api.RedissonClient;
import org.redisson.config.Config;

public class RedisManager {

    private final RedissonClient client;

    public RedisManager(String redisUrl) {
        Config config = new Config();
        config.useSingleServer().setAddress(redisUrl);
        this.client = Redisson.create(config);
    }

    public RedissonClient getClient() {
        return client;
    }

    public void shutdown() {
        client.shutdown();
    }
}