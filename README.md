# Penalty Shootout

A live 1v1 penalty shootout built to keep running when a game server dies.

## Run it

Requires Docker.

```sh
cp .env.example .env
docker compose up --build
```

Open http://localhost:3000. It should say "Connected to server-a".

Stop it with `docker compose down`. Add `-v` to also erase the database.

## Develop

Backend, with Java 21 and Maven:

```sh
docker compose up -d mysql redis
cd backend && mvn spring-boot:run
```

Frontend, with Node 22:

```sh
cd frontend && npm install && npm run dev
```

If you change the password in `.env`, also set `MYSQL_PASSWORD` when running the backend outside Docker.

## Test

```sh
cd backend && mvn verify
cd frontend && npm test
```

## Design

See [docs/design.md](docs/design.md).
