package com.timotheus.matchmaking.worker;

import com.timotheus.matchmaking.match.Match;
import com.timotheus.matchmaking.match.MatchState;
import com.timotheus.matchmaking.queue.QueueService;
import com.timotheus.matchmaking.redis.RedisKeys;
import org.redisson.api.RedissonClient;
import org.slf4j.Logger;

import java.util.List;
import java.util.UUID;

public class MatchmakingWorker implements Runnable {

    private final QueueService queueService;
    private final RedissonClient redis;
    private final Logger logger;

    public MatchmakingWorker(QueueService queueService, RedissonClient redis, Logger logger) {
        this.queueService = queueService;
        this.redis = redis;
        this.logger = logger;
    }

    @Override
    public void run() {
        List<UUID> players = queueService.tryPopMatch();
        if (players.isEmpty()) {
            return;
        }

        String matchId = UUID.randomUUID().toString();
        Match match = new Match(matchId, players, MatchState.CREATED);

        String matchKey = RedisKeys.MATCH_PREFIX + matchId;

        // Match-Metadaten
        var matchMap = redis.getMap(matchKey);
        matchMap.put("state", match.getState().name());

        // Spieler als Redis-SET speichern (WICHTIG!)
        var playersSet = redis.getSet(matchKey + ":players");
        for (UUID uuid : players) {
            playersSet.add(uuid.toString());
        }

        logger.info("Created match {} with players {}", matchId, players);
    }
}