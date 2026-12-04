# Ammo Guesser

A browser game for guessing Escape from Tarkov ammunition. The project is being migrated in small steps so the existing game and Supabase Daily Challenge can keep working during the course transition.

## Current structure

- `ammo-guesser-core/` — Vite + React frontend build. The existing game logic and Supabase Daily Challenge remain in the original HTML/JavaScript while individual interface parts are migrated to React.
- `ammo-guesser-java/` — isolated Java 21 / Spring Boot module demonstrating the ammunition comparison logic through a REST endpoint.
- `netlify.toml` — configures Netlify to build the React/Vite frontend from `ammo-guesser-core`.

## Frontend (React)

Requirements: Node.js 22.12 or newer.

```bash
cd ammo-guesser-core
npm install
npm run dev
```

Create a production build:

```bash
npm run build
npm run preview
```

The language selector (Portuguese, English and Russian) is the first interface component migrated to React. It uses React state and sends a browser event to the existing translation layer. The language preference remains stored in localStorage.

The `MotionEffects` component adds small interface animations without rewriting the existing game:
- `useState` controls when the page entrance animation starts.
- `useEffect` connects and cleans up browser animation and click listeners.
- The CSS adds entrance transitions, button feedback, animated ammunition options and result rows.
- The `prefers-reduced-motion` media query reduces animations for users who request less motion in their operating system.

## Java backend module

Requirements: JDK 21 and Maven 3.9 or newer.

```bash
cd ammo-guesser-java
mvn spring-boot:run
```

The sample endpoint is:

```http
POST http://localhost:8080/api/ammo/compare
Content-Type: application/json
```

It accepts a `guess` and a `secret` ammo snapshot and returns field-by-field comparisons. See [ammo-guesser-java/README.md](ammo-guesser-java/README.md) for a complete request example.

**Important:** this Java service is currently a standalone learning/integration module. It is not deployed or connected to the public website. The live Daily Challenge still uses the authenticated Supabase Edge Function `ammo-guesser-api`. The Java demo accepts the secret in the request body, so it must not be used with the real daily answer or exposed as a production game endpoint in its current form.

## Supabase

The live Daily Challenge continues to use:

- Anonymous Supabase Auth sessions to identify players.
- The `ammo-guesser-api` Edge Function to validate the session and process daily state/start/guess actions.
- Server-side database functions and restricted `service_role` permissions.

Never put a Supabase secret or `service_role` key in frontend code.

## Deployment

Netlify builds the frontend using the root `netlify.toml`. The Java module needs a separate Java-capable host before it can be used by a deployed frontend. The current branch is a migration/study branch and does not change the production `main` branch by itself.
