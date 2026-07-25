# NGO Management Portal — Frontend

React 18 + Vite frontend for the NGO Profile Spring Boot backend
(`/api/ngos`).

## Setup

```bash
npm install
npm run dev
```

Make sure the Spring Boot backend is running on `localhost:8080` first.
Vite's dev server proxies every `/api/*` request straight through to it
(see `vite.config.js`) — the backend has no CORS configuration, so this
avoids needing one.

## What's built

All 13 requested pages, routed under `src/routes/AppRoutes.jsx`:

| Page | Route |
|---|---|
| Login (UI only — no backend auth endpoint exists) | `/login` |
| Dashboard | `/` |
| NGO List | `/ngos` |
| Create NGO | `/ngos/new` |
| Edit NGO | `/ngos/:ngoId/edit` |
| NGO Details (tabs, complete profile) | `/ngos/:ngoId` |
| Registration | `/ngos/:ngoId/registration/edit` |
| Tax Details (PAN/GST) | `/ngos/:ngoId/tax-details/edit` |
| Tax Exemption (12A/80G) | `/ngos/:ngoId/tax-exemption/edit` |
| FCRA | `/ngos/:ngoId/fcra/edit` |
| Bank Accounts | `/ngos/:ngoId/bank-accounts` (+ `/new`, `/:accountId/edit`) |
| Branches | `/ngos/:ngoId/branches` (+ `/new`, `/:branchId/edit`) |

Registration/Tax Details/Tax Exemption/FCRA are 1:1 child resources with no
delete or list endpoint on the backend, so each is a single create-or-update
form (see `src/hooks/useSingletonChildResource.js`). Bank Accounts and
Branches are 1:many with full CRUD.

## Folder structure

```
src/
  components/common/   # FormField, TextInput, Select, DatePicker, SwitchInput,
                        # DataTable, DetailRow, ConfirmDialog, Loader, EmptyState
  layouts/              # DashboardLayout (sidebar + app bar)
  pages/                # one file per route
  services/             # axiosInstance.js + one service file per backend resource
  hooks/                # useSingletonChildResource
  routes/               # routePaths.js (constants + buildRoute helpers), AppRoutes.jsx
  theme/                # MUI theme
  utils/                # enums.js — mirrors backend enums exactly
```

## Notes

- `src/services/axiosInstance.js` normalizes backend errors: success responses
  are raw DTOs, but errors come back as `{ success:false, message, errors[] }`
  (from `GlobalExceptionHandler`) — every failed call rejects with a
  consistent `{ message, errors, status }` shape.
- The Dashboard's counts (NGOs, branches, bank accounts, registrations, tax
  details, active FCRA) are computed client-side from `getAllNgos()` +
  `getCompleteProfile()` per NGO, since the backend has no aggregate/summary
  endpoint.
- Every build in this project was verified with `npm run build` before
  delivery.
