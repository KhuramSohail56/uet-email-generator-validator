# 📧 University Email Generator & Verification Tool

An automated Java-based utility developed to generate, format, and validate student email addresses for **UET Taxila** based on official academic roll number and domain patterns. The project includes both a CLI engine and an interactive **Java Swing GUI**.

---

## 📌 Project Overview

During academic and outbound communication campaigns, finding and verifying student leads manually can be time-consuming. This tool automates the process by:
- Deriving student email addresses systematically using batch years, departmental prefixes, and roll numbers.
- Validating the generated syntax using robust Regular Expressions (Regex) against the official university domain pattern (`@students.uettaxila.edu.pk`).
- Exporting validated lists directly to `.txt` files for outbound workflows.

---

## 🚀 Features

- **Automated Generation:** Generates email lists across custom batch years and departmental codes (SE, CS, EE, ME, etc.).
- **Syntax Validation:** Regex-driven validation engine filters out malformed or dead patterns.
- **Interactive GUI:** Built with Java Swing for simple parameter configuration and live data table viewing.
- **Export Functionality:** One-click export to save valid leads cleanly into a text file.

---

## 🛠️ Tech Stack

- **Language:** Java (JDK 8+)
- **GUI Framework:** Java Swing / AWT
- **Core Packages:** `java.util.regex`, `java.io`, `javax.swing`
- **IDE:** Eclipse IDE / VS Code

---

## 📐 Email Pattern & Format

The validation engine checks against the standard student email convention:
$$\text{Regex Pattern: } \texttt{\textasciicircum[0-9]\{2\}-[A-Z]\{2,4\}-[0-9]\{1,3\}@students\textbackslash.uettaxila\textbackslash.edu\textbackslash.pk\$}$$

* **Format:** `[Batch]-[Dept]-[RollNo]@students.uettaxila.edu.pk`
* **Example:** `24-SE-72@students.uettaxila.edu.pk`

---

## 💻 How to Run

### Method 1: Using Eclipse / IntelliJ / VS Code
1. Clone this repository:
   ```bash
   git clone [https://github.com/your-username/your-repo-name.git](https://github.com/your-username/your-repo-name.git)
Open the project inside your preferred Java IDE.

Run UetEmailGeneratorGUI.java (for GUI) or UetEmailGenerator.java (for CLI).

Method 2: Command Line Interface (CLI)
Bash
javac UetEmailGeneratorGUI.java
java UetEmailGeneratorGUI
📄 Output Sample
When exported, the resulting uet_taxila_emails.txt is structured as:

Plaintext
24-SE-01@students.uettaxila.edu.pk
24-SE-02@students.uettaxila.edu.pk
24-SE-03@students.uettaxila.edu.pk
...
24-SE-75@students.uettaxila.edu.pk
