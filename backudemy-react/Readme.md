# Backademy — Frontend (backudemy-react)

A minimal React + TypeScript frontend scaffold using Vite. This folder contains the UI for the Backademy project and includes a small development setup with HMR, TypeScript, and ESLint preconfigured.

## Introduction

This repository is a Vite-powered React application written in TypeScript. It's intended as the frontend for Backademy and provides a fast local development experience and a production-ready build pipeline.

## Install (Windows PowerShell)

Prerequisites:
- Node.js (recommended >= 16)

Open PowerShell in the project root (`d:\my_project\backudemy\backudemy-react`) and run:

```powershell
npm install
```

Available npm scripts (from `package.json`):

- Start dev server (HMR):

```powershell
npm run dev
```

- Build production bundle:

```powershell
npm run build
```

- Preview the production build locally:

```powershell
npm run preview
```

- Run ESLint:

```powershell
npm run lint
```

If you use yarn or pnpm, equivalent commands are `yarn`/`yarn dev` or `pnpm install`/`pnpm dev`.

## Tech Stack

- React 19
- TypeScript
- Vite (dev server & build)
- ESLint (with sensible TypeScript rules)
- @vitejs/plugin-react

Dev dependencies include TypeScript, ESLint, and Vite-related tooling. See `package.json` for exact versions.

## Notes

- This README intentionally keeps instructions minimal. If you want CI, deployment, or environment-specific docs added (Netlify, Vercel, Docker, etc.), tell me which target and I'll add a short guide.

---

Original template notes were removed and replaced with this project-focused README.
