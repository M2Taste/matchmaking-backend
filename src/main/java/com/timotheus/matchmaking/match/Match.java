package com.timotheus.matchmaking.match;

import java.util.List;
import java.util.UUID;

public class Match {

    private final String matchId;
    private final List<UUID> players;
    private final MatchState state;

    public Match(String matchId, List<UUID> players, MatchState state) {
        this.matchId = matchId;
        this.players = players;
        this.state = state;
    }

    public String getMatchId() {
        return matchId;
    }

    public List<UUID> getPlayers() {
        return players;
    }

    public MatchState getState() {
        return state;
    }
}