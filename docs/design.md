# Penalty Shootout: design doc

Status: draft. Replace every **TODO** before starting Phase 2.

## Problem

Two players take turns shooting and diving in a live penalty shootout. The match must
continue, with no round lost or counted twice, when a game server dies.

## Goals

- Players connected to different servers can play each other
- A match survives losing any one game server
- Each round is resolved exactly once

## Out of scope for 1.0

Kafka leaderboard, Crowd mode, ratings, animations, public deployment.

Redis and MySQL each run as a single instance, so losing either stops the game. That is an
accepted limit for 1.0.

## Game rules

 **Zones:** nine. TOP_LEFT, TOP_CENTER, TOP_RIGHT, MIDDLE_LEFT, CENTER,
   MIDDLE_RIGHT, BOTTOM_LEFT, BOTTOM_CENTER, BOTTOM_RIGHT.
2. **Goal or save:** saved if both players pick the same zone. Otherwise a goal.
3. **First shooter:** chosen at random, then players alternate.
4. **Shooter times out:** the shot goes to CENTER.
5. **Keeper times out:** the keeper stays in CENTER.
6. **Both time out:** both default to CENTER, so it is saved. After three such
   kicks in a row, the match is cancelled with no winner.
7. **Disconnecting:** a player has 30 seconds to return, then forfeits. Kick timers
   keep running. If both are gone for 30 seconds, the match is cancelled.
8. **Early finish:** the match ends once a player's lead is larger than the number
   of kicks the opponent has left.
9. **Sudden death:** if tied after five kicks each, players take one kick each per
   pair until one scores and the other misses. There is no limit on pairs.

## Architecture

React talks to Nginx, which forwards requests to the game servers. Live match state is in
Redis. Finished results are in MySQL.

No server owns a match. Any server can load it from Redis and continue it.

## Resolving a round exactly once

1. Each round's deadline is stored in Redis with the match.
2. When it passes, a server claims the round with an atomic Redis operation that expires.
3. If that server crashes, the claim expires and another server takes over.
4. A unique constraint on `(match_id, round_number)` rejects any duplicate that gets through.

## Alternatives considered

**TODO:** in two or three sentences each, why not (a) keep matches in one server's memory,

Rejected because the match state is lost
if that server dies. The player would reconnect to another server that has never heard
of the match. Players connected to different servers also couldn't play each other.

and (b) keep live state in MySQL?

This would work, but MySQL does extra work to save
every change safely to disk, which short-lived match state doesn't need. Redis can also expire keys automatically, so if a server crashes while resolving a kick, another can take over. The tradeoff is that Redis may lose recent data if it crashes, so finished matches are saved in MySQL.

## Open questions

are saves too rare with nine zones
