---
name: supabase-local
description: Local Supabase environment setup, schema migrations, and local auth/database development without paid cloud infrastructure.
---

# Supabase Local Development Skill

Manage a 100% free local Supabase stack (PostgreSQL, Auth, Storage, Edge Functions) on your workstation via the official Supabase CLI.

## Core Commands

### 1. Initialize Supabase in Project
```bash
npx supabase init
```
This generates the `supabase/` folder with configuration and migration directories.

### 2. Start Local Supabase Stack
```bash
npx supabase start
```
Starts local Docker containers for:
- **Studio Dashboard:** `http://localhost:54323`
- **API URL:** `http://localhost:54321`
- **Database (PostgreSQL):** `postgresql://postgres:postgres@localhost:54322/postgres`

### 3. Database Migrations
```bash
# Create a new migration file
npx supabase migration new create_projects_table

# Apply pending migrations locally
npx supabase db reset
```

### 4. Stop Local Stack
```bash
npx supabase stop
```
