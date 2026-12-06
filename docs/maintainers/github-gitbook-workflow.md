# GitHub and GitBook Workflow

The BeastWithdraw wiki source lives in [`docs/gitbook/`](../gitbook/README.md). The repository-root `.gitbook.yaml` points GitBook to that folder, and [`SUMMARY.md`](../gitbook/SUMMARY.md) controls page order. Use the same repository workflow as the BeastTokens wiki.

## Review and push the docs

The repository is `MrAxeTv/BeastWithdraw_Maven`. Stage only the documentation paths when preparing a wiki-only commit:

```powershell
git status --short -- .gitbook.yaml docs
git add -- .gitbook.yaml docs/gitbook docs/maintainers/github-gitbook-workflow.md
git diff --cached --stat
git commit -m "Add BeastWithdraw GitBook wiki"
git push origin HEAD
```

Use the branch selected in GitBook. To preview changes separately, push a docs branch and sync it to a draft space.

## Connect the BeastWithdraw space

1. In GitBook, open the BeastWithdraw space and set up Git Sync for GitHub.
2. Authorize the GitBook GitHub app for `MrAxeTv/BeastWithdraw_Maven` and select the branch containing these files.
3. Use the repository root as the project directory so GitBook reads the root `.gitbook.yaml`. That file selects `docs/gitbook/` as the content root. If you already manage the space through site-level directory mapping, map the space to `docs/gitbook/`, where it can discover `README.md` and `SUMMARY.md` directly.
4. Choose **GitHub → GitBook** for the initial sync into the intended space. Preview the page order, images, and links in GitBook before publishing.

See GitBook's [initial sync guide](https://gitbook.com/docs/guides/editing-and-publishing-documentation/import-or-migrate-your-content-to-gitbook-with-git-sync) and [content configuration reference](https://gitbook.com/docs/docs-as-code/git-sync/content-configuration).

## Maintain the wiki

- Start with `FEATURE_TRACKER.yml`, then confirm commands, configuration keys, defaults, and editions in the relevant source and resources.
- Update the relevant page with each feature change. Update `SUMMARY.md` when you add, move, or remove a page.
- Keep screenshots needed by the wiki under `docs/gitbook/assets/images/` and link to them with relative paths. Reuse an existing screenshot when it still matches the interface.
