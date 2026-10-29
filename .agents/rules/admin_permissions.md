# Admin System & Page Permissions Rule

This rule governs how all administrative systems, management modules, dashboards, and pages must define, register, guard, and synchronize roles and permissions across BharatMC.

---

## 1. Permission Naming Format

All admin permissions MUST adhere to a consistent hierarchy:

| Permission Pattern | Purpose | Example |
| :--- | :--- | :--- |
| `admin.<feature>.view` | Read-only view access to a page, table, metrics, or dashboard tab | `admin.giftcards.view` |
| `admin.<feature>.edit` | Permission to create, modify, configure, or toggle settings | `admin.giftcards.edit` |
| `admin.<feature>.manage` | Full lifecycle operations (delete, revoke, bulk actions, force execute) | `admin.giftcards.manage` |

> [!NOTE]
> For pages containing sub-tabs (such as **Analytics Tabs**, **Settings Tabs**, or **Sales Tabs**), define individual granular view permissions formatted as:
> `admin.<feature>.<tab>.view` (e.g. `admin.analytics.servers.view`, `admin.analytics.voting.view`, `admin.analytics.web.view`).
> Filter the tab navigation array dynamically using `hasPermission(tab.permission) || hasPermission('admin.<feature>.view')` so users without permission to a tab never see the tab or its data.

---

## 2. Mandatory Synchronization Checklist

Whenever a new admin page or admin subsystem is added to the codebase, you **MUST** complete all of the following steps:

### Step 1: Register in Frontend Centralized Permissions
Add the new permission item(s) to [`bmc/frontend/src/config/permissions.ts`](file:///d:/BharatMC/BharatMC%20V5.0/bmc/frontend/src/config/permissions.ts) under the appropriate category (`PERMISSION_OPTIONS`):
```typescript
{
    id: 'admin.<feature>.view',
    label: 'View <Feature Name>',
    desc: 'Read-only access to <Feature Name> and analytics'
},
{
    id: 'admin.<feature>.edit',
    label: 'Edit <Feature Name>',
    desc: 'Create and configure <Feature Name>'
}
```

### Step 2: Guard the Route in `App.tsx`
Wrap the route with `<PermissionRoute>` requiring the specific `.view` permission:
```tsx
<Route 
    path="<feature-route>" 
    element={
        <PermissionRoute requiredPermission="admin.<feature>.view">
            <FeatureAdminPage />
        </PermissionRoute>
    } 
/>
```

### Step 3: Add to Navigation Menu in `AdminLayout.tsx`
In [`AdminLayout.tsx`](file:///d:/BharatMC/BharatMC%20V5.0/bmc/frontend/src/pages/admin/AdminLayout.tsx), define the navigation entry inside `navigationSections` with the matching `requiredPermission`:
```typescript
{ 
    name: '<Feature Display Name>', 
    path: '/admin/<feature-route>', 
    icon: FiIconName, 
    requiredPermission: 'admin.<feature>.view' 
}
```

### Step 4: Protect Backend Endpoints in `routes/*.ts`
Protect the API routes with `requirePermission`:
```typescript
import { requirePermission } from '../middleware/authMiddleware';

// Read access
router.get('/', requirePermission('admin.<feature>.view'), getFeatureData);

// Mutation access
router.post('/', requirePermission('admin.<feature>.edit'), createFeatureItem);
router.delete('/:id', requirePermission('admin.<feature>.manage'), deleteFeatureItem);
```

### Step 5: Update Preset Role Defaults in `roleMiddleware.ts`
If the new feature should be accessible by default preset roles (e.g., `manager`, `developer`, `moderator`), update `ROLE_PERMISSIONS` in [`bmc/backend/middleware/roleMiddleware.ts`](file:///d:/BharatMC/BharatMC%20V5.0/bmc/backend/middleware/roleMiddleware.ts).

---

## 3. Prohibitions & Anti-Patterns
- ❌ **Do NOT** reuse generic permissions like `admin.settings.view` for independent systems (e.g., Database Connections, Shortlinks, Discord Tickets, Active Sessions).
- ❌ **Do NOT** hardcode permission lists in UI components — always import `PERMISSION_OPTIONS` from `bmc/frontend/src/config/permissions.ts`.
- ❌ **Do NOT** introduce un-namespaced random permission strings (e.g. `do_gift_card`).
