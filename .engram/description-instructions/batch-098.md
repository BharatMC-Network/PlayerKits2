# Node Description Batch 99 of 127

Engram is running in assistant/skill mode (no API key). You are the host
assistant (Claude Code / Codex / Gemini CLI). Read the prompt below and write
your JSON answer to the answer file.

## Prompt

You are documenting nodes in a knowledge graph.
For each entry below, write ONE concise factual plain-language sentence
describing what it is or does. Use only the provided context.
For a code symbol (kind=code-symbol — a function, class, or constant),
describe what the function/symbol does based on its name, source location
and neighbors — e.g. "Resolves the configured ontology profile from graphify.yaml.".
Write every description in English (en). Do not switch languages.
No marketing language.
Respond ONLY with a JSON object mapping each node id (as a string) to its
one-sentence description — no prose, no markdown fences.

- "model_playerdatakit_playerdatakit_setcooldown": ".setCooldown()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerDataKit.java:L29 | neighbors=[PlayerDataKit]
- "model_playerdatakit_playerdatakit_setname": ".setName()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerDataKit.java:L21 | neighbors=[PlayerDataKit]
- "model_playerdatakit_playerdatakit_setonetime": ".setOneTime()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerDataKit.java:L37 | neighbors=[PlayerDataKit]
- "offlineplayerjob": "OfflinePlayerJob" | kind=code-symbol | neighbors=[CommandJobManager]
- "patch_checkout_content": "content" | kind=code-symbol | source=patch_checkout.js:L3 | neighbors=[patch_checkout.js]
- "patch_checkout_fs": "fs" | kind=code-symbol | source=patch_checkout.js:L1 | neighbors=[patch_checkout.js]
- "patch_checkout_lines_catchorderidx": "catchOrderIdx" | kind=code-symbol | source=patch_checkout_lines.js:L27 | neighbors=[patch_checkout_lines.js]
- "patch_checkout_lines_catchpayuidx": "catchPayUIdx" | kind=code-symbol | source=patch_checkout_lines.js:L32 | neighbors=[patch_checkout_lines.js]
- "patch_checkout_lines_content": "content" | kind=code-symbol | source=patch_checkout_lines.js:L3 | neighbors=[patch_checkout_lines.js]
- "patch_checkout_lines_effectidx": "effectIdx" | kind=code-symbol | source=patch_checkout_lines.js:L15 | neighbors=[patch_checkout_lines.js]
- "patch_checkout_lines_fs": "fs" | kind=code-symbol | source=patch_checkout_lines.js:L1 | neighbors=[patch_checkout_lines.js]
- "patch_checkout_lines_handleidx": "handleIdx" | kind=code-symbol | source=patch_checkout_lines.js:L21 | neighbors=[patch_checkout_lines.js]
- "patch_checkout_lines_iscrlf": "isCRLF" | kind=code-symbol | source=patch_checkout_lines.js:L4 | neighbors=[patch_checkout_lines.js]
- "patch_checkout_lines_lines": "lines" | kind=code-symbol | source=patch_checkout_lines.js:L6 | neighbors=[patch_checkout_lines.js]
- "patch_checkout_lines_refidx": "refIdx" | kind=code-symbol | source=patch_checkout_lines.js:L9 | neighbors=[patch_checkout_lines.js]
- "patch_checkout_wallet_ui_content": "content" | kind=code-symbol | source=patch_checkout_wallet_ui.js:L3 | neighbors=[patch_checkout_wallet_ui.js]
- "patch_checkout_wallet_ui_discountspanidx": "discountSpanIdx" | kind=code-symbol | source=patch_checkout_wallet_ui.js:L10 | neighbors=[patch_checkout_wallet_ui.js]
- "patch_checkout_wallet_ui_fs": "fs" | kind=code-symbol | source=patch_checkout_wallet_ui.js:L1 | neighbors=[patch_checkout_wallet_ui.js]
- "patch_checkout_wallet_ui_iscrlf": "isCRLF" | kind=code-symbol | source=patch_checkout_wallet_ui.js:L4 | neighbors=[patch_checkout_wallet_ui.js]
- "patch_checkout_wallet_ui_lines": "lines" | kind=code-symbol | source=patch_checkout_wallet_ui.js:L6 | neighbors=[patch_checkout_wallet_ui.js]
- "patch_checkout_wallet_ui_paybtniconsidx": "payBtnIconsIdx" | kind=code-symbol | source=patch_checkout_wallet_ui.js:L30 | neighbors=[patch_checkout_wallet_ui.js]
- "patch_order_controller_checkstartidx": "checkStartIdx" | kind=code-symbol | source=patch_order_controller.js:L11 | neighbors=[patch_order_controller.js]
- "patch_order_controller_content": "content" | kind=code-symbol | source=patch_order_controller.js:L3 | neighbors=[patch_order_controller.js]
- "patch_order_controller_deductstartidx": "deductStartIdx" | kind=code-symbol | source=patch_order_controller.js:L64 | neighbors=[patch_order_controller.js]
- "patch_order_controller_fs": "fs" | kind=code-symbol | source=patch_order_controller.js:L1 | neighbors=[patch_order_controller.js]
- "patch_order_controller_iscrlf": "isCRLF" | kind=code-symbol | source=patch_order_controller.js:L4 | neighbors=[patch_order_controller.js]
- "patch_order_controller_lines": "lines" | kind=code-symbol | source=patch_order_controller.js:L6 | neighbors=[patch_order_controller.js]
- "patch_order_controller_locklineidx": "lockLineIdx" | kind=code-symbol | source=patch_order_controller.js:L123 | neighbors=[patch_order_controller.js]
- "patch_order_controller_refundpvidx": "refundPvIdx" | kind=code-symbol | source=patch_order_controller.js:L174 | neighbors=[patch_order_controller.js]
- "patch_order_controller_topupidx": "topupIdx" | kind=code-symbol | source=patch_order_controller.js:L202 | neighbors=[patch_order_controller.js]
- "patch_order_controller_updatedpvidx": "updatedPvIdx" | kind=code-symbol | source=patch_order_controller.js:L154 | neighbors=[patch_order_controller.js]
- "patch_order_controller_updateresidx": "updateResIdx" | kind=code-symbol | source=patch_order_controller.js:L129 | neighbors=[patch_order_controller.js]
- "patch_order_wallet_security_content": "content" | kind=code-symbol | source=patch_order_wallet_security.js:L3 | neighbors=[patch_order_wallet_security.js]
- "patch_order_wallet_security_fs": "fs" | kind=code-symbol | source=patch_order_wallet_security.js:L1 | neighbors=[patch_order_wallet_security.js]
- "patch_order_wallet_security_iscrlf": "isCRLF" | kind=code-symbol | source=patch_order_wallet_security.js:L4 | neighbors=[patch_order_wallet_security.js]
- "patch_order_wallet_security_lines": "lines" | kind=code-symbol | source=patch_order_wallet_security.js:L6 | neighbors=[patch_order_wallet_security.js]
- "patch_server_content": "content" | kind=code-symbol | source=patch_server.js:L3 | neighbors=[patch_server.js]
- "patch_server_fs": "fs" | kind=code-symbol | source=patch_server.js:L1 | neighbors=[patch_server.js]
- "patch_server_idx": "idx" | kind=code-symbol | source=patch_server.js:L8 | neighbors=[patch_server.js]
- "patch_server_iscrlf": "isCRLF" | kind=code-symbol | source=patch_server.js:L4 | neighbors=[patch_server.js]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-098.json

Keep each description factual and concise (one sentence). No markdown, no prose
outside the JSON object. It is acceptable to omit a node if context is
insufficient — but include every node you can ground confidently.

Example answer format:
```json
{
  "node_id_1": "Resolves the configured ontology profile from graphify.yaml.",
  "node_id_2": "Colonel James Barclay, an antagonist in The Crooked Man."
}
```
