# Ammo Guesser

A small Escape from Tarkov ammo guessing game built with plain HTML, CSS, and JavaScript. No build step or framework is needed.

The page itself is written in Portuguese. The source comments and this README are in English to make the project easier to understand and maintain.

## What's included

- `index.html` — the complete game. It includes the ammo list, search and caliber filters, Free Play mode, and the Daily Challenge interface.
- The Daily Challenge connects to a Supabase Edge Function named `ammo-guesser-api`.

## Run it locally

You can open `index.html` in a browser. Free Play runs in the browser. The Daily Challenge needs the Supabase project and Edge Function to be available.

## Supabase setup

The HTML contains the project's Supabase URL and a **Publishable key**. Publishable keys are designed to be used in browser applications. Never replace this with a Supabase Secret key or the legacy `service_role` key.

For the Daily Challenge to work, make sure that:

1. Anonymous sign-ins are enabled in Supabase Authentication.
2. The `ammo-guesser-api` Edge Function is deployed.
3. The database tables, functions, and Row Level Security policies required by the Edge Function have been created.
4. The Edge Function validates the caller and keeps the secret daily ammo answer on the server. The browser should only receive the comparison results it needs to show the hints.

## Publish with Netlify

1. Create a GitHub repository and upload `index.html` and this `README.md` to the repository root.
2. In Netlify, choose **Add new site → Import an existing project**.
3. Connect the GitHub repository.
4. Leave the build command empty. Set the publish directory to `.` (the repository root).
5. Deploy the site.

After the first deploy, you can attach your custom domain in Netlify's **Domain management** settings. Configure the DNS records at the provider that currently manages your domain's DNS.

## Project notes

- Free Play is stored locally in the browser.
- Daily Challenge progress and shared daily statistics depend on the Supabase backend.
- The page loads the Supabase JavaScript client from jsDelivr, so an internet connection is needed for the online mode.
- The game data is provided for entertainment and may change as Escape from Tarkov updates.
