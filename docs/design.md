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

1. How many zones can a player choose from, and what are they called? **TODO**
2. When is a shot a goal, and when is it saved? **TODO**
3. Who shoots first? **TODO**
4. The shooter doesn't choose in time. What happens? **TODO**
5. The keeper doesn't choose in time. What happens? **TODO**
6. Neither player chooses in time. What happens? **TODO**
7. A player disconnects. How long can they be gone before they forfeit? **TODO**
8. Does the match end early once one player can't catch up? **TODO**
9. How does sudden death work, and is there a limit? **TODO**

Already decided: five kicks each, a ten-second timer per kick, then sudden death.
One round is one kick, so a match has at least ten rounds unless rule 8 ends it early.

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
and (b) keep live state in MySQL?

## Open questions

**TODO**
