# Ammo Guesser — Java module

This is an isolated Spring Boot module that demonstrates the ammo comparison logic in Java.

## Requirements

- JDK 21
- Maven 3.9+

## Run locally

From this directory:

```bash
mvn spring-boot:run
```

The API starts at `http://localhost:8080`.

## Example request

```http
POST /api/ammo/compare
Content-Type: application/json
```

```json
{
  "guess": {
    "name": "5.56x45 M855",
    "caliber": "5.56x45",
    "damage": 54,
    "penetration": 31,
    "fragmentation": 40,
    "velocity": 922
  },
  "secret": {
    "name": "5.56x45 M855A1",
    "caliber": "5.56x45",
    "damage": 49,
    "penetration": 44,
    "fragmentation": 44,
    "velocity": 945
  }
}
```

The response reports whether each attribute matches and, when numeric values differ, whether the secret value is higher (`UP`) or lower (`DOWN`).

## Important architecture note

This module is a learning/integration slice. The deployed website still uses the existing Supabase Edge Function for the daily challenge. The comparison endpoint accepts both the guess and the secret in its request, so it is suitable for local demonstrations and tests only. Do not expose the real daily secret through this endpoint. A production Java integration would need to authenticate the player and retrieve/compare the secret only on the server.
