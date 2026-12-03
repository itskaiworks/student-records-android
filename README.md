# Student Records

A simple Android app for managing student records. It lets you **Create, Read, Update and Delete** students (name, course, year level). Records are saved on the phone in a Room (SQLite) database, so they stay after the app is closed.

Built with **Kotlin**, **Jetpack Compose** and **Room**. The team used **Git**, **GitHub** and **Android Studio** to work together.

Team Motto: Rest before you get tired

Team Motto:
Zyrus Catalonia - "Kung kaya ng iba, ipagawa mo sakanila"
Team Motto: Build it clean, break it early, fix it once.

## Screenshot

_Add an emulator screenshot here once the app works:_

![Student Records app](screenshots/app.png)

## Team

| Member | Name | Role | Feature | Branch |
|---|---|---|---|---|
| 1 | COSINO | Team Leader / Repo Maintainer | Project setup, database, theme | `feature/setup-theme` |
| 2 | CRUZ | Developer | Create: add student screen | `feature/create` |
| 3 | CATALONIA | Developer | Read: student list and search | `feature/read` |
| 4 | CRISOSTOMO | Developer | Update: edit student screen | `feature/update` |
| 5 | COSINO | Developer | Delete: confirmation dialog | `feature/delete-docs` |

## Features

- **Create:** add a student with name, course and year level (1 to 5). Blank fields or an invalid year show an error.
- **Read:** see all students sorted by name, and search by name or course.
- **Update:** tap a student to edit their details.
- **Delete:** remove a student after a confirmation dialog.
- **Theme:** works in both light and dark mode.

## How to clone and run

### What you need
- Git (check with `git --version`)
- The latest stable Android Studio, with the Android SDK installed
- An emulator (Device Manager > Create Virtual Device) or an Android phone with USB debugging on
- A GitHub account that has accepted the repository invitation

### Steps
1. Open Android Studio. On the Welcome screen click **Clone Repository** (or **File > New > Project from Version Control**).
2. Open the **GitHub** tab, select `student-records-android` and click **Clone**. Click **Trust Project** when asked.
3. Wait for the Gradle sync to finish. The first sync can take several minutes.
4. Choose your emulator or phone, then click **Run** (the green triangle).

Terminal alternative:

```
git clone https://github.com/<owner>/student-records-android.git
```

If the database structure changed since you last ran the app, uninstall the old app from the emulator first.

## Project structure

```
app/src/main/java/com/example/studentrecords/
├── MainActivity.kt          (screen switching)
├── StudentViewModel.kt      (shared ViewModel)
├── data/                    (Room: Student, StudentDao, AppDatabase)
├── util/Validation.kt       (input checks)
└── ui/                      (screens, dialog and theme)
```

## Team rules

1. Nobody pushes directly to `main`. All changes go through a pull request.
2. Every pull request needs at least one approval from the assigned reviewer.
3. Pull the latest `main` before starting work each session.
4. Commit small and often, with messages like `feat: validate year level on add screen`.
5. Only the Team Leader changes Gradle files.
6. The project must build and run before you open a pull request.

Commit prefixes: `feat:` new feature, `fix:` bug fix, `docs:` documentation, `style:` formatting or theme, `chore:` setup, Gradle or maintenance.
