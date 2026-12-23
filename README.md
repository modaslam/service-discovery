# service-discovery

Three small Spring Boot services that find each other through a Eureka registry. You call the gateway, and it looks up where `simple-service` is running and passes the request on.

```mermaid
flowchart LR
  you([You]) --> gateway[service-gateway :50001]
  gateway --> a[simple-service]
  gateway --> b[simple-service]
  gateway -. looks up addresses .-> registry[service-registry :50000]
  a -. registers .-> registry
  b -. registers .-> registry
```

## Run it

You need Docker.

```sh
docker compose up --build
```

This starts the registry, the gateway and two copies of `simple-service`. Give them about half a minute to register, then call the gateway a few times:

```sh
curl http://localhost:50001/api/simple-service/
```

```json
{"message":"Request received!","instance":"simple-service:b366845a-a892-4caa-aabd-677103486c6c"}
```

The `instance` value alternates because the gateway spreads requests over both copies. The registry lists everything that has registered at http://localhost:50000.

To see it adapt, start a third copy:

```sh
docker compose up -d --scale simple-service=3
```

## Where things are

| Folder | What it does |
| --- | --- |
| `service-registry` | The Eureka server |
| `service-gateway` | Spring Cloud Gateway. Its one route is in `application.yml` |
| `simple-service` | A REST endpoint that says which instance answered |

## Run it without Docker

You need Java 25. Start each service in its own terminal, with the registry first:

```sh
./mvnw -pl service-registry spring-boot:run
./mvnw -pl service-gateway spring-boot:run
./mvnw -pl simple-service spring-boot:run
```

Set `PORT` to run a second `simple-service` next to the first. Set `EUREKA_URL` if the registry is on another machine.

`./mvnw verify` runs the tests.
