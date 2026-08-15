Online Examination System - Java Swing
A GUI-based online examination system built using standard Java Swing and the JDK only.
Features
Username and password login
Profile update before starting the exam
Change display name and password
One MCQ at a time
Four radio-button options
Next and Previous navigation
30-minute countdown timer
Automatic submission when the timer reaches zero
Manual submit with confirmation dialog
Result screen with score and time taken
Correct/incorrect answer breakdown
Quit confirmation while an exam is running
Logout from the result screen
No external libraries or database required
Default Login
Username: student
Password: student123
Project Structure
OnlineExamSystem/
├── src/
│   └── com/
│       └── examsystem/
│           ├── Main.java
│           ├── model/
│           │   ├── Question.java
│           │   └── UserAccount.java
│           ├── data/
│           │   └── AppData.java
│           └── ui/
│               ├── MainFrame.java
│               ├── LoginPanel.java
│               ├── ProfilePanel.java
│               ├── ExamPanel.java
│               └── ResultPanel.java
└── README.md
Requirements
JDK 8 or later
VS Code, IntelliJ IDEA, Eclipse, or command prompt
Run using Command Prompt
Open the terminal inside the OnlineExamSystem folder.
Windows
mkdir out
javac -d out src\com\examsystem\Main.java src\com\examsystem\model\Question.java src\com\examsystem\model\UserAccount.java src\com\examsystem\data\AppData.java src\com\examsystem\ui\MainFrame.java src\com\examsystem\ui\LoginPanel.java src\com\examsystem\ui\ProfilePanel.java src\com\examsystem\ui\ExamPanel.java src\com\examsystem\ui\ResultPanel.java
java -cp out com.examsystem.Main
Linux/macOS
mkdir -p out
javac -d out $(find src -name "*.java")
java -cp out com.examsystem.Main
Run in VS Code
Install a JDK.
Install the Java Extension Pack in VS Code.
Open the OnlineExamSystem folder.
Open src/com/examsystem/Main.java.
Click the Run button above main.
Login with student / student123.
Notes
The application stores users and questions in memory, so changes are lost when the program closes. This keeps the project dependency-free and easy to run with the JDK.