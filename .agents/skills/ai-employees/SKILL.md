---
name: ai-employees
description: Autonomous business execution fleet (8 AI Employees with 60 scheduled routines for GTM, SEO, Web Dev, Social, Ads, Sales, Support, and Chief of Staff).
---

# AI Employees Framework

`ai-employees` by Mark Fulton is an open-source autonomous business fleet. Each "employee" is a structured kit of scheduled routines covering a distinct business role.

## The Eight AI Employees

1. **`gtm-engineer` (GTM Engineer):** Go-to-market, positioning, launch board, outbound drafts, directory submissions, weekly scoreboard.
2. **`seo-employee` (SEO/AEO Employee):** Keyword research, daily article drafting, search engine indexing, AI answer engine visibility (Perplexity/ChatGPT/Gemini search).
3. **`web-dev-employee` (Web Dev Employee):** Site health monitoring, error triage, atomic bug fixes on Git branches, dependency auditing.
4. **`social-media-employee` (Social Media Employee):** Multi-platform drafts in your brand voice, reply queues, scheduled veto windows.
5. **`ad-manager-employee` (Ad Manager Employee):** Account reads, ad creative sets, build sheets, weekly change proposals (spends only upon manual approval).
6. **`sales-employee` (Sales Employee):** Prospect sweeps, tailored cold outreach drafts, persistent follow-up sequences.
7. **`customer-satisfaction-employee` (Customer Satisfaction Employee):** Inbox sweeps, priority support drafts, churn risk detection with evidence.
8. **`chief-of-staff` (Chief of Staff):** Reads logs from all other 7 employees, flags stalled routines, and presents the top 3 tactical moves each morning.

---

## How to Hire / Deploy an Employee

### 1. Hire into Workspace via CLI
```bash
# Hire an employee into a local folder
ai-employees hire gtm-engineer --to ./team/gtm-engineer
ai-employees hire web-dev-employee --to ./team/web-dev-employee
ai-employees hire seo-employee --to ./team/seo-employee
```

### 2. Onboarding Prompt for the Agent
Once copied into the folder, open your coding agent (Claude Code, VS Code Cline, Cursor) and run:
> *"Install the [Employee Name] from this folder. Research our business from our website, set up the dashboard, and initialize the routine schedules."*
