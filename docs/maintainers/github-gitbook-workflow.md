# GitHub and GitBook Workflow

The BeastWithdraw wiki source lives in [`docs/gitbook/`](../gitbook/README.md). The root `gitbook-docs.yaml` maps a dedicated GitBook site to that folder, and [`SUMMARY.md`](../gitbook/SUMMARY.md) controls page order.

## Review and push the docs

The repository is `MrAxeTv/BeastWithdraw_Maven`. Stage only the documentation paths when preparing a wiki-only commit:

```powershell
git status --short -- .gitbook.yaml gitbook-docs.yaml docs
git add -- .gitbook.yaml gitbook-docs.yaml docs/gitbook docs/maintainers/github-gitbook-workflow.md
git diff --cached --stat
git commit -m "Add BeastWithdraw GitBook wiki"
git push origin HEAD
```

Use the branch selected in GitBook. To preview changes separately, push a docs branch and sync it to a draft space.

## Sync a dedicated BeastWithdraw site

1. In GitBook, open the empty BeastWithdraw docs site and choose **Git Sync** with GitHub.
2. Select `MrAxeTv/BeastWithdraw_Maven` and branch `master`. Keep **Project directory** at `./`.
3. Choose **GitHub → GitBook** for the initial sync. GitBook reads `gitbook-docs.yaml` and creates a BeastWithdraw space from `docs/gitbook/`.
4. Click **Sync**, then check the Welcome page, navigation, and images before publishing. Keep the `beastwithdraw` space key stable in later edits so GitBook keeps the same space.

## Sync a single BeastWithdraw space

1. In GitBook, open the BeastWithdraw space and set up Git Sync for GitHub.
2. Authorize the GitBook GitHub app for `MrAxeTv/BeastWithdraw_Maven` and select the branch containing these files.
3. Select **Space Git Sync** if GitBook asks for a scope. The root `.gitbook.yaml` selects `docs/gitbook/` as the content root.
4. Choose **GitHub → GitBook** for the initial sync into the intended space. Preview the page order, images, and links in GitBook before publishing.

See GitBook's [initial sync guide](https://gitbook.com/docs/guides/editing-and-publishing-documentation/import-or-migrate-your-content-to-gitbook-with-git-sync) and [content configuration reference](https://gitbook.com/docs/docs-as-code/git-sync/content-configuration).

## Maintain the wiki

- Start with `FEATURE_TRACKER.yml`, then confirm commands, configuration keys, defaults, and editions in the relevant source and resources.
- Update the relevant page with each feature change. Update `SUMMARY.md` when you add, move, or remove a page.
- Keep screenshots needed by the wiki under `docs/gitbook/assets/images/` and link to them with relative paths. Reuse an existing screenshot when it still matches the interface.
