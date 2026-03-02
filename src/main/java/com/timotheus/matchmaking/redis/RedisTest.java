package com.timotheus.matchmaking.redis;

import org.redisson.Redisson;
import org.redisson.api.RedissonClient;
import org.redisson.config.Config;

import java.util.UUID;

public class RedisTest {

    public static void main(String[] args) {
        Config config = new Config();
        config.useSingleServer().setAddress("redis://127.0.0.1:6379");

        RedissonClient redis = Redisson.create(config);

        redis.getDeque("queue:1v1").add(UUID.randomUUID().toString());
        redis.getDeque("queue:1v1").add(UUID.randomUUID().toString());

        System.out.println("Test players pushed to queue");

        redis.shutdown();
    }
}