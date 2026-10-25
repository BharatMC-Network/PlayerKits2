# Proposal: Modernized BharatMC Header Navigation

## Why
Redesign the primary global header navigation (`Navbar.tsx`) according to the approved interactive design:
- Left-aligned navigation tabs clustered directly next to the clickable Logo (which acts as the home anchor, removing the redundant standalone "Home" tab).
- Full screen width (`w-full px-4 lg:px-8`) responsive container with `rounded-b-[18px]` bottom corner curve.
- Active tab styling with Radiant Gold (`#FFC107`) gradient pill, dark high-contrast text (`#0D0D12`), and subtle glow.
- Explore mega-menu with dynamic tab labeling (replacing "Explore" with the active feature/gamemode name when on a sub-page).
- Integrated right-hand dock with notifications, cart, and user profile / login components.
- Mobile drawer with structured categories and quick action cards.

## Scope
- Modify `bmc/frontend/src/components/homepage/Navbar.tsx`
- Ensure full TypeScript type-safety and route matching.
- Maintain existing context integrations (`UserContext`, `UniversalNotificationContext`, `CartContext`, `CartSidebarContext`).
