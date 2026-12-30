# Course Management

An Android app written in Java where a student can register, log in, manage courses and view a weekly class schedule. It was built as an Android Application Development assignment. The app installs under the name **Assignment 2**.

## Features

- **Splash screen** that opens the login screen after 2.5 seconds
- **Accounts:** register, log in, log out, and reset a forgotten password (the recovery email is simulated)
- **Input validation** on the account and course forms
- **Dashboard** with three tabs (Dashboard, Courses, Schedule) and a navigation drawer
- **Courses:** add, view, edit, delete and share, saved in SQLite
- **Menus:** options menu in the toolbar, long-press context menu (Edit, Delete), and a three-dot popup menu (View Details, Share Course)
- **Schedule:** a fixed weekly timetable
- **Profile** screen showing the user's name and email

The Attendance, Messages and Settings cards are placeholders. Tapping one only shows a short message.

## Tech stack

| Item | Version |
|---|---|
| Language | Java (source and target 11) |
| Minimum SDK | 24 (Android 7.0) |
| Compile and target SDK | 37 |
| Android Gradle Plugin | 9.4.1 |
| Gradle | 9.6.0 |
| Gradle daemon JDK | 25 |
| AppCompat | 1.8.0 |
| Material Components | 1.14.0 |
| Activity KTX | 1.13.0 |
| ConstraintLayout | 2.2.2 |

## Getting started

1. Download or clone the project.
2. In Android Studio, choose **File > Open** and select the `course-management-master` folder.
3. Wait for Gradle sync to finish. Install Android SDK 37 if prompted.
4. Select an emulator or device running Android 7.0 or later.
5. Click **Run**.

To build from the command line (requires a configured Android SDK and JDK):

```bash
# macOS / Linux
chmod +x gradlew
./gradlew assembleDebug

# Windows
gradlew.bat assembleDebug
```

The APK is created in `app/build/outputs/apk/debug/`.

## How to use

1. Tap the register link on the login screen. The name needs at least 3 characters and the password at least 6.
2. Log in with the same email and password.
3. Open the **Courses** tab. Five sample courses are added on first use.
4. Tap the **+** button to add a course (1 to 6 credit hours).
5. Long-press a course to edit or delete it, or use the three dots to view or share it.

## Project structure

```
app/src/main/
├── AndroidManifest.xml
├── java/com/example/assignment2/
│   ├── SplashActivity.java          # Launch screen
│   ├── LoginActivity.java           # Sign in
│   ├── RegisterActivity.java        # Create account
│   ├── ForgotPasswordActivity.java  # Simulated recovery
│   ├── ResetPasswordActivity.java   # Set new password
│   ├── DashboardActivity.java       # Toolbar, tabs, drawer
│   ├── ProfileActivity.java         # User profile
│   ├── DashboardPagerAdapter.java   # Supplies the three tabs
│   ├── HomeFragment.java            # Module cards
│   ├── CoursesFragment.java         # Course list and dialogs
│   ├── ScheduleFragment.java        # Timetable
│   ├── CourseAdapter.java           # RecyclerView adapter
│   ├── Course.java                  # Course model
│   ├── DatabaseHelper.java          # SQLite operations
│   ├── SessionManager.java          # Account data (SharedPreferences)
│   └── MainActivity.java            # Empty, not used
└── res/                             # Layouts, menus, drawables, values
```

## Data storage

**Courses** are stored in the SQLite database `courses.db`, table `courses`:

| Column | Type |
|---|---|
| id | INTEGER, primary key, auto-increment |
| name | TEXT, required |
| teacher | TEXT, required |
| credits | INTEGER, required |

**Account details** are stored in SharedPreferences (`assignment2_prefs`).

## Known limitations

- Only one account can be stored. Registering again replaces it.
- The password is saved as plain text, so the app is not suitable for real user data.
- Password recovery does not verify that the person owns the email address.
- The login state is saved but never checked, so the login screen appears on every launch.
- Courses are shared by the whole app and are not linked to a particular account.
- The schedule is hard-coded in `res/values/a3_values.xml` and does not update when courses change.
- Upgrading the database version deletes all saved courses.
