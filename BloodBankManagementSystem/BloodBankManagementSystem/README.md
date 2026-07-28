# Blood Bank Management System (Console Version)

A simple, menu-driven, console-based Blood Bank Management System written in
plain Java. No database, no frontend, no server — just `Scanner` for input
and `System.out` for output, storing everything in `ArrayList`s while the
program is running.

---

## 1. Project Structure

```
BloodBankManagementSystem/
│
├── src/
│   ├── Main.java
│   ├── model/
│   │     ├── Donor.java
│   │     ├── Patient.java
│   │     └── BloodBank.java
│   │
│   ├── service/
│   │     └── BloodBankService.java
│   │
│   └── util/
│         └── DatabaseConnection.java   (placeholder only — not used)
│
└── README.md
```

- **model/** — plain data classes (Donor, Patient, BloodBank) with fields,
  constructors, getters/setters.
- **service/** — `BloodBankService.java` holds the actual business logic
  (add/search/update/delete donors, register patients, manage stock, handle
  requests) and stores everything in `ArrayList`s in memory.
- **Main.java** — the console menu. It only reads input, calls the service,
  and prints results — it has no business logic of its own.
- **util/DatabaseConnection.java** — an empty placeholder, included only to
  match the requested folder structure. It is NOT used anywhere in this
  version, since this project intentionally has no database.

---

## 2. How to create this structure in VS Code

1. Open VS Code.
2. Click **File → Open Folder...** and create/select a new empty folder
   named `BloodBankManagementSystem`.
3. In the VS Code Explorer panel, create the folders and files exactly like
   this (right-click → **New Folder** / **New File**):
   - `src` (folder)
     - `Main.java` (file — goes directly inside `src`)
     - `model` (folder)
       - `Donor.java`
       - `Patient.java`
       - `BloodBank.java`
     - `service` (folder)
       - `BloodBankService.java`
     - `util` (folder)
       - `DatabaseConnection.java`
4. Copy the contents of each file below into the matching file in your
   project.

> Tip: If you have the **Extension Pack for Java** installed in VS Code, it
> will give you syntax highlighting, error-checking, and a "Run" button
> above `main()` — but it is not required; the plain terminal steps below
> work with just a JDK installed, no extensions needed.

---

## 3. How to compile

Open the built-in VS Code terminal (**Terminal → New Terminal**), then
navigate into the `src` folder:

```bash
cd BloodBankManagementSystem/src
```

Compile the project with:

```bash
javac Main.java
```

Because `Main.java` imports `model.Donor`, `model.Patient`, `model.BloodBank`,
and `service.BloodBankService`, running `javac Main.java` from inside `src`
automatically finds and compiles those files too (since their folders
`model/` and `service/` sit right next to `Main.java`, matching their
package declarations). You'll see `.class` files appear inside `src`,
`src/model`, and `src/service` after this step — that means it worked.

---

## 4. How to run

Still inside the `src` folder, run:

```bash
java Main
```

The menu will appear directly in your terminal:

```
===== BLOOD BANK MANAGEMENT SYSTEM =====
1. Add Donor
2. View Donors
3. Search Donor by Blood Group
4. Add Blood Stock
5. View Blood Stock
6. Request Blood
7. Register Patient
8. View Patients
9. Update Donor Details
10. Delete Donor
11. Exit
=========================================
Enter your choice:
```

Type a number and press Enter to use each feature. Choose `11` to exit.

---

## 5. Notes

- **Data is temporary.** Everything is stored in memory (`ArrayList`s), so
  all donors, patients, and stock levels reset every time you stop and
  restart the program. This is expected and matches the requirement to
  avoid using a database.
- **Input validation.** The program will keep re-asking for input if you
  type something invalid (letters where a number is expected, an empty
  name, an unrecognized blood group, etc.) instead of crashing.
- **Blood groups accepted:** `A+`, `A-`, `B+`, `B-`, `AB+`, `AB-`, `O+`, `O-`
  (entered in any case — the program automatically converts to uppercase).
- **Requesting blood** checks the current stock first: if there's enough,
  it deducts the units and approves the request; otherwise it prints
  `Blood Not Available!` and nothing is deducted.
