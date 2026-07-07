# Job Portal System

A desktop application that lets employers post jobs and job seekers apply for them — built entirely in Java without any web frameworks.

I built this project to practice connecting a Java Swing UI to a real database using JDBC and SQLite. Everything from the login flow to the dashboards is wired up and functional.

---

## What it does

- Users can register as either an **Employer** or a **Job Seeker**
- Employers can post jobs and see who applied
- Job seekers can browse listings and submit applications
- All data is stored locally in an SQLite database that gets created automatically on first run

---

## Tech used

- **Java Swing** — for the graphical user interface (GUI) components
- **JDBC (Java Database Connectivity)** — for connecting to the SQLite database
- **SQLite** — as the database management system to store all user and job data locally

---

## Project files

```
JobPortal/
├── FrameLogin.java          # Login screen
├── RegisterFrame.java       # Registration screen
├── EmployerDashboard.java   # Employer side
├── SeekerDashboard.java     # Job seeker side
├── DBConnection.java        # DB setup and connection logic
├── sqlite-jdbc.jar          # SQLite driver
└── jobportal.db             # Auto-created on first run
```

---

## Running it locally

You'll need Java JDK installed and the `sqlite-jdbc.jar` file in the project folder.

```powershell
# Compile
javac -cp ".;sqlite-jdbc.jar" *.java

# Run
java -cp ".;sqlite-jdbc.jar" FrameLogin
```

If you get a database lock error, it usually means a previous Java process is still running. Fix it with:

```powershell
taskkill /F /IM java.exe
```

Then run it again and it should work fine.

---

## Usage

1. Launch the application and create an account as either an **Employer** or a **Job Seeker**.
2. Employers can post new job listings and review incoming applications from the dashboard.
3. Job seekers can browse available jobs and apply with a single click.
4. All data is saved automatically — no setup or configuration needed.

---

## Author

Namra Haseeb — CS undergrad at Integral University  
[GitHub](https://github.com/Namra-Haseeb) · [LinkedIn](#)
