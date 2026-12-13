# Mobile App Development (class work)

Android projects I built for the Mobile App Development course at SMIU, Karachi. Each folder is a separate Android Studio project, mostly in Java.

These are lab tasks and assignments, kept here as a record of how I learned Android. My finished app from this course is **[Kisan Bazaar](https://github.com/Yaqoob-Samoon/farmers-marketplace-app)**, a farmers marketplace with a live Node.js API and a downloadable APK.

## Projects

| Folder | What it does | What it practises |
|---|---|---|
| [`AssMAD`](AssMAD) | HRMS Portal: a home screen with two cards. **View Directory** shows every employee in a 2-column grid with their initial, job title and department. **Add Employee** posts a new employee to the API. | Retrofit + Gson, REST GET/POST, `RecyclerView` with `GridLayoutManager`, multiple activities and intents, form validation |
| [`asss3`](asss3) | Employee list shown as business cards (name, job, department, email, ID), with a floating button to add an employee. The list reloads in `onResume`, so a new employee appears straight away. | Retrofit, `RecyclerView` card layout, `FloatingActionButton`, activity lifecycle, defensive null checks |
| [`Assignment`](Assignment) | Two lists on one screen: 2,000 generated rows, and student report cards showing marks and percentages for three subjects. | `RecyclerView` adapters and view holders, model classes, table-style item layouts |
| [`finalc1`](finalc1) | Three fragments added to one activity at the same time. | `FragmentManager` and `FragmentTransaction` |
| [`finalc2`](finalc2) | Bottom navigation that switches between Home, Cart and Settings fragments. | `BottomNavigationView`, menu resources, replacing fragments |

## Lab tasks and homework

Smaller weekly exercises are in [`lab-tasks/`](lab-tasks). Grouped by what they cover:

| Topic | Folders |
|---|---|
| Student forms and result cards: enter marks, pick a photo, see percentages in a list | `Asssignment`, `assignment2`, `Student_Card2`, `StudentResultCards`, `practice` |
| Registration forms with spinners and custom adapters (CNIC registration, voter registration with a splash screen) | `class_form`, `class_work`, `class_form3` |
| Fragments: e-voting screens, a gallery + calculator + form app | `class_form2`, `FragmentHomeWork2`, `HomeWorkkk`, `HomeWorkkk2` |
| Calculators, splash screens and simple input forms | `HomeWork`, `MyApplication2` |
| Starter projects (Android Studio templates, little or no code of my own) | `AndroidApp`, `AndroidApp2`, `AndroidApp3`, `Assignment3`, `HomeWork2`, `MyApplication`, `Student_Card`, `T_form` |

## Running a project

1. In Android Studio choose **File → Open** and pick one project folder, for example `finalc2`, not the whole repo.
2. Let Gradle sync, then run it on an emulator or a phone (minSdk 24).

`AssMAD` and `asss3` read from a local REST API on port 5000, which serves the classic HR sample schema (employees, jobs, departments, locations). That server isn't in this repo, and the `BASE_URL` in `RetrofitClient.java` is the lab machine's address on the local Wi-Fi, so change it to your own server before running these two.

## Built with

Java · Android SDK (minSdk 24) · AndroidX · Material Components · Retrofit 2 + Gson
