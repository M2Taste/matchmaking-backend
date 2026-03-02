package com.timotheus.matchmaking.queue;

import com.timotheus.matchmaking.redis.RedisKeys;
import org.redisson.api.RDeque;
import org.redisson.api.RedissonClient;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class QueueService {

    private final RDeque<String> queue;

    public QueueService(RedissonClient redis) {
        this.queue = redis.getDeque(RedisKeys.QUEUE_1V1);
    }

    public void enqueue(UUID player) {
        queue.addLast(player.toString());
    }

    public List<UUID> tryPopMatch() {
        if (queue.size() < 2) {
            return List.of();
        }

        List<UUID> players = new ArrayList<>(2);
        players.add(UUID.fromString(queue.pollFirst()));
        players.add(UUID.fromString(queue.pollFirst()));
        return players;
    }
}