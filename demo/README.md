# Traffic Event Generator

Minimal Spring Boot service on Java 17 that generates random traffic events inside Moscow and sends them to Kafka topic `traffic-events`.

## Stack

- Java 17
- Spring Boot 3
- Spring Kafka
- Gradle

## Event model

The service now produces two kinds of actions:

- `BLOCK` - apply road restriction
- `UNBLOCK` - remove a previously applied restriction

`UNBLOCK` events reuse the same `eventId`, coordinates and radius of the original blocking event.

## Example JSON

```json
{
  "eventId": "7a7f0df4-b96d-4d73-bf76-9f993b6269c2",
  "eventType": "ROAD_CLOSED",
  "action": "BLOCK",
  "lat": 55.751244,
  "lon": 37.618423,
  "radiusMeters": 300,
  "createdAt": "2026-04-10T12:00:00Z"
}
```

Example unblock event for the same zone:

```json
{
  "eventId": "7a7f0df4-b96d-4d73-bf76-9f993b6269c2",
  "eventType": "ROAD_CLOSED",
  "action": "UNBLOCK",
  "lat": 55.751244,
  "lon": 37.618423,
  "radiusMeters": 300,
  "createdAt": "2026-04-10T12:05:00Z"
}
```

## REST endpoints

- `POST /api/events/generate` - generate and send random event
- `POST /api/events` - send event manually

Manual send example:

```bash
curl -X POST http://localhost:8081/api/events ^
  -H "Content-Type: application/json" ^
  -d "{\"eventType\":\"ACCIDENT\",\"action\":\"BLOCK\",\"lat\":55.751244,\"lon\":37.618423,\"radiusMeters\":500}"
```

If `eventId` is omitted, the service generates it automatically.
If `createdAt` is omitted, the service sets current time automatically.

## Run

1. Start Kafka on `localhost:9092`
2. Run the service:

```bash
gradlew.bat bootRun
```

3. Trigger random generation:

```bash
curl -X POST http://localhost:8081/api/events/generate
```
