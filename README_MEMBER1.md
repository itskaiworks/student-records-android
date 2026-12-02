# Member 1 Package: Team Leader / Repo Maintainer

Branch: feature/setup-theme (Part 3). The starter code itself is pushed to main in Part 1.

## Step by step (follows the lab PDF)

### Part 1: Create the project and repo
1. Android Studio: New Project > Empty Activity.
   Name: Student Records | Package: com.example.studentrecords | Min SDK: API 24 | Build config: Kotlin DSL.
2. Run it once. It should show "Hello Android!".
3. Add the starter code:
   a. Apply the three Gradle edits in the gradle-changes/ folder, then Sync Now.
   b. Copy the app/ folder from this zip over your project's app/ folder (say Yes to replace).
      This adds: data/*, StudentViewModel.kt, MainActivity.kt, the 4 UI placeholders,
      util/Validation.kt, ui/theme/*, and res/values/strings.xml.
   c. Press Alt+Enter on any red name to add its import.
   d. Run again. The app should show "TODO: Member 3 - student list".
4. Open .gitignore and confirm it lists /local.properties, .gradle and /build.
5. Git > GitHub > Share Project on GitHub. Repo name: student-records-android. Untick Private.
6. Commit message: chore: add starter project structure
7. Check GitHub shows app/ and the Gradle files.
8. Settings > Collaborators > Add people: Members 2-5 (4 invitations).
9. Settings > Branches > Add rule for main: Require a pull request before merging, 1 approval.

Checkpoint 1: repo has the starter, it runs, 4 invitations accepted, main is protected.

### Part 3: Your branch (feature/setup-theme), 3+ commits
Example commits:
- chore: add Room, KSP and starter data layer
- style: add team light and dark colour scheme
- style: set app name in strings.xml
Push and open a PR with Member 5 as your reviewer. You review Member 2's PR.

### Later
- After Member 5 merges the README/sample data, add this line in AppDatabase.kt's builder:
      .addCallback(SampleDataCallback())
- Part 4: merge approved PRs in this order: setup-theme > delete-docs > create > read > update.
- Part 5: add "Team motto: TBD" to README.md via a quick PR, merge the first motto PR.
- Part 6: Build > Build APK(s), then tag v1.0.0 and publish the release with app-debug.apk.
