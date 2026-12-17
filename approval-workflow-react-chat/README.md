# Approval Workflow React Frontend (Stage 5)

This Vite/React app implements the screens and API calls in the Stage 9 guide. The complete Java source lives in the ZIP's final project; this app targets the earlier Stage 5 API contract documented by the guide.

## Run

Requirements: Node.js 20.19+ (or 22.12+) and npm.

```sh
npm install
npm run dev
```

Open http://localhost:5173. Vite proxies `/api` through `API_TARGET` from `.env`. The default target is the Stage 5 Render service in the guide. Override it in `.env.local` for another Stage 5-compatible backend, then restart Vite.

The Java backend in `../../final-project/backend` is a later API version with different paths and response behavior; it is not a drop-in target for this guide's client.
