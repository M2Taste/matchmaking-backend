package com.timotheus.matchmaking;

import com.timotheus.matchmaking.queue.QueueService;
import com.timotheus.matchmaking.redis.RedisManager;
import com.timotheus.matchmaking.worker.MatchmakingWorker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class MatchmakingApplication {

    private static final Logger logger =
            LoggerFactory.getLogger(MatchmakingApplication.class);

    public static void main(String[] args) {
        String redisUrl = "redis://127.0.0.1:6379";

        RedisManager redisManager = new RedisManager(redisUrl);
        QueueService queueService =
                new QueueService(redisManager.getClient());

        var scheduler = Executors.newSingleThreadScheduledExecutor();
        scheduler.scheduleAtFixedRate(
                new MatchmakingWorker(queueService,
                        redisManager.getClient(),
                        logger),
                0, 2, TimeUnit.SECONDS
        );

        logger.info("Matchmaking backend started.");
    }
}