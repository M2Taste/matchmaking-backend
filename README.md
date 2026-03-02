Matchmaking Backend is a standalone Java service responsible for creating matches based on queued players.

It operates independently from Minecraft servers and uses Redis as a coordination layer to expose match state and player assignments to other system components.

The backend focuses on deterministic matchmaking, clean state modeling, and network-safe communication.

Standalone Java application

Queue-based matchmaking logic

Redis-based match state storage

Deterministic match IDs

Decoupled from Minecraft runtime


This project is part of a distributed matchmaking system consisting of:
- a standalone backend service
- a Paper plugin for player interaction
- a Velocity plugin for proxy-level routing
