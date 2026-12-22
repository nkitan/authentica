---
title: Contributing to authentica
description: Development setup, checks, and commit standards for authentica.
status: accepted
owner: nkitan
updated: 2026-12-22
tags: [contributing, android]
source_of_truth_for: contributor-workflow
---

# Contributing

```bash
./gradlew test
./gradlew lint
./scripts/verify.sh
```

Never commit `.idea/`, APKs, keystores, or `.env*` files. Follow Conventional Commits (`<= 50` chars, imperative, no AI `Co-authored-by`).
