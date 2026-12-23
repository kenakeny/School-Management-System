# School Management System

A Java Swing application for admins, teachers and students, with data stored in local files.
NetBeans project, JDK 17 or newer.

## Screenshots

### Module Report & Grade Analytics
![Module Report & Grade Analytics](docs/screenshots/module-report.png)

### Student Grades & Transcript
![Student Grades & Transcript](docs/screenshots/view-grades.png)

### Search Modules & Students
![Search Dialog](docs/screenshots/search-dialog.png)

<details>
<summary>More screens (Sign In & Admin Dashboard)</summary>

![Sign In](docs/screenshots/signin.png)
![Admin Dashboard](docs/screenshots/admin-dashboard.png)

</details>

## Layout

| Path | Contents |
|---|---|
| `src/schoolmanagement/` | Domain classes, persistence, `Main` |
| `src/Exceptions/` | Checked exceptions |
| `src/GUI/` | Swing screens (`.form` files belong to the NetBeans GUI builder) |
| `src/images/` | Icons and backgrounds, loaded from the classpath |
| `test/` | `SchoolManagementTest.java` |
| `lib/AbsoluteLayout.jar` | NetBeans layout library |

## Architecture

- `Person` is the base of `Admin`, `Teacher` and `Student`. Email identifies an account.
- A `Module` has a teacher, credits, capacity, time slots, an optional department and `Assessment`s.
- An `Enrollment` links a student to a module and time slot, and holds the marks.
- Each domain class keeps its own static list and saves it to a file in the working directory
  (`admins.txt`, `teachers.txt`, `students.txt`, `Module.txt`, `enrollment.txt`, `assessment.txt`).
  The files are Java serialization data despite the extension.
- Each file holds its own copies of referenced objects, so getters such as `Enrollment.getModule()`
  look up the current record by email or module code.
- `DataStore` replaces files via a temporary file. An unreadable file is copied to `*.corrupt` before
  anything can overwrite it.
- Set `-Dschool.data.dir=<dir>` to keep the data somewhere else.

Rules: emails are unique per account type; module codes are unique (ignoring case); a student takes
at most 6 modules, each once, within capacity; a module's assessments total at most 100 marks.

## Features

- **Accounts:** sign up, sign in, edit details, change password.
- **Admin:** add, update and remove modules (removal also deletes its enrollments and marks), and
  module reports.
- **Teacher:** define assessments and record marks.
- **Student:** enroll, change or cancel enrollments, view grades.
- **GPA and transcript** (`Transcript`): weighted and plain GPA on a 4.0 scale (A ≥ 90, B ≥ 80,
  C ≥ 70, D ≥ 60, else F), grade distribution, export to text or CSV.
  *Student → View Grades → Transcript menu.*
- **Search and filter** (`SearchService`): modules by code, name, department or teacher, filtered by
  open or full; students by name, email or module, filtered by enrolled or not.
  *Admin → Tools menu*, which also sets module departments.
- **Grade analytics** (`GradeAnalytics`): enrolled, graded, mean, median, min, max, pass rate and a
  CSV grade report. *Admin → Module Report.*
- **Modernized Swing UI** (`GUI.UITheme`): pure Java Swing with Nimbus Look & Feel (with fallback),
  deep-navy/slate + crisp white surface + indigo accent palette, consistent typography and button
  hierarchy, striped tables, KPI summary headers on Grades & Transcript and Module Report, centered
  windows, and `DISPOSE_ON_CLOSE` on secondary/child windows. NetBeans `.form` layouts stay intact.

A module counts toward GPA and statistics only once every one of its assessments is marked.

## Build, run, test

Run these from the project root. Images are read from `src`, so it is on the run classpath.

PowerShell:

```powershell
javac -encoding UTF-8 -d out -cp lib/AbsoluteLayout.jar (Get-ChildItem -Recurse src,test -Filter *.java).FullName
java -cp "out;src;lib/AbsoluteLayout.jar" schoolmanagement.Main
java -cp "out;lib/AbsoluteLayout.jar" SchoolManagementTest
```

bash (Linux or macOS; in Git Bash on Windows use `;` instead of `:` in `-cp`):

```bash
javac -encoding UTF-8 -d out -cp lib/AbsoluteLayout.jar src/*/*.java test/*.java
java -cp out:src:lib/AbsoluteLayout.jar schoolmanagement.Main
java -cp out:lib/AbsoluteLayout.jar SchoolManagementTest
```

The tests exit with code 0 when everything passes. They work in a temporary directory and only read
the data files in the project root.

## Known limitations

- Passwords are stored unencrypted.
- A teacher can edit assessments and marks for any module, not only their own.
- Files are not locked; run one instance at a time.

## License

Licensed under the [MIT + NO CLAUDE License (MITNC-1.0)](LICENSE).
