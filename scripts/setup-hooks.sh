#!/usr/bin/env bash
set -euo pipefail
# Initialize husky hooks (Husky v9+)
npx husky init
echo "Husky initialized. If you had existing hooks, they remain in .husky/"
echo "If Git hooks aren't triggering, run: git config core.hooksPath .husky"
