# Ammo Guesser

A small Escape from Tarkov ammo guessing game built with plain HTML, CSS, and JavaScript. No build step or framework is needed.

The page itself is written in Portuguese. The source comments and this README are in English to make the project easier to understand and maintain.

## What's included

- `index.html` — the complete game. It includes the ammo list, search and caliber filters, Free Play mode, and the Daily Challenge interface.
- The Daily Challenge connects to a Supabase Edge Function named `ammo-guesser-api`.

## Run it locally

You can open `index.html` in a browser. Free Play runs in the browser. The Daily Challenge needs the Supabase project and Edge Function to be available.

## Supabase setup

The HTML contains the project's Supabase URL and a **Publishable key**. 
For the Daily Challenge to work, make sure that:

1. Anonymous sign-ins are enabled in Supabase Authentication.
2. The `ammo-guesser-api` Edge Function is deployed.
3. The database tables, functions, and Row Level Security policies required by the Edge Function have been created.
4. The Edge Function validates the caller and keeps the secret daily ammo answer on the server. The browser should only receive the comparison results it needs to show the hints.


## Project notes

- Free Play is stored locally in the browser.
- Daily Challenge progress and shared daily statistics depend on the Supabase backend.
- The page loads the Supabase JavaScript client from jsDelivr, so an internet connection is needed for the online mode.
- The game data is provided for entertainment and may change as Escape from Tarkov updates.
- The data for the ammo and such is pulled from https://www.eft-ammo.com/ so thank you for the awesome info.
- Project made by Tangi with ZED's help
-
- If you whant to use the site just go to tangi.lat
- <img width="415" height="739" alt="images" src="https://github.com/user-attachments/assets/3ab80aae-7597-47c0-8808-354990e8d1ec" />

