# 📝 Java To-Do List

![Java](https://img.shields.io/badge/Java-8+-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/UI-Swing-007396?style=flat-square)
![Single file](https://img.shields.io/badge/source-1_file-blue?style=flat-square)
![No dependencies](https://img.shields.io/badge/dependencies-none-lightgrey?style=flat-square)
![License](https://img.shields.io/badge/license-MIT-green?style=flat-square)

**Java To-Do List** is a small desktop task manager written in plain **Java Swing**: one source file, no libraries, no build tool. Type a task and a due date, add it to the list, mark it as done, edit or remove it, and press **Save** to keep your list in a `tasks.txt` file that is loaded again the next time you start the app.

![Task list](./screenshots/task-list.jpg)

## 📑 Table of Contents

- [Features](#-features)
- [Screenshots](#-screenshots)
- [How to Use](#-how-to-use)
- [Getting Started](#️-getting-started)
- [Project Structure](#-project-structure)
- [Technologies Used](#-technologies-used)
- [Contributing](#-contributing)
- [License](#-license)
- [Connect with Me](#-connect-with-me)

## 🚀 Features

- **Add tasks** with a text and a due date: click **Add** or just press **Enter** in either field.
- **Date check**: the due date must be a real date in `dd-mm-yyyy` format (`31-02-2027` is rejected with a message).
- **Mark as completed**: **Completed** toggles the selected task between `✗` (open, red) and `✓` (done, green).
- **Edit**: change the text and due date of the selected task; the dialogs start with the current values.
- **Remove**: delete the selected task.
- **Save and reload**: **Save** writes every task to `tasks.txt`; the file is read back automatically on the next start.
- **Zero setup**: one `Main.java`, compiled with `javac`, runs on any JDK 8 or newer.

## 👀 Screenshots

| Empty list | Typing a new task |
| :---: | :---: |
| ![Empty list](./screenshots/empty.jpg) | ![Typing a new task](./screenshots/add-task.jpg) |
| **Open and completed tasks** | **Invalid due date** |
| ![Open and completed tasks](./screenshots/task-list.jpg) | ![Invalid due date](./screenshots/invalid-date.jpg) |
| **Saved to tasks.txt** | **Tasks loaded after a restart** |
| ![Saved to tasks.txt](./screenshots/save.jpg) | ![Tasks loaded after a restart](./screenshots/reloaded.jpg) |

> The screenshots show the app's real Swing components (Metal look and feel), rendered on a headless Linux server and placed in a window frame.

## 🧭 How to Use

| Action | How |
| --- | --- |
| Add a task | Fill in **Task** and **Due Date** (`dd-mm-yyyy`), then click **Add** or press **Enter** |
| Complete / reopen a task | Select it in the list and click **Completed** |
| Edit a task | Select it, click **Edit**, enter the new text, then the new due date |
| Remove a task | Select it and click **Remove** |
| Keep your list | Click **Save**: the tasks are written to `tasks.txt` in the folder you started the app from |

Tasks that are not saved are lost when the window is closed. `tasks.txt` is a plain text file with one task per line (completed flag, due date, text, separated by tabs):

```text
0	05-01-2027	Finish the Java Swing homework
1	02-01-2027	Buy groceries for the week
```

## 🛠️ Getting Started

### Requirements

- **JDK 8 or newer** (tested with OpenJDK 21); `javac -version` should work in your terminal
- A desktop session (Windows, macOS or Linux with a display), because Swing needs a screen to open the window

### 1️⃣ Clone the repository

```bash
git clone https://github.com/Iqbolshoh/java-todo-list.git
cd java-todo-list
```

### 2️⃣ Compile

```bash
javac -d out src/Main.java
```

### 3️⃣ Run

```bash
java -cp out Main
```

`tasks.txt` is created in the current folder when you click **Save**, so start the app from the same folder each time to get your list back.

### Open in an IDE

The repository also contains an IntelliJ IDEA project (`.idea/`, `java-todo-list.iml`): open the folder and run `Main`.

## 📂 Project Structure

```
java-todo-list/
├── src/
│   └── Main.java          # The whole app:
│                          #   Main               – window, input fields, buttons, save/load
│                          #   TaskItem           – one task (text, due date, completed flag)
│                          #   CustomListRenderer – colours open/completed tasks in the list
├── screenshots/           # Images used in this README
├── .idea/, *.iml          # IntelliJ IDEA project files
├── LICENSE
└── README.md
```

## 🖥 Technologies Used

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/Swing-007396?style=for-the-badge&logo=java&logoColor=white)
![IntelliJ IDEA](https://img.shields.io/badge/IntelliJ_IDEA-000000?style=for-the-badge&logo=intellijidea&logoColor=white)

- **Swing**: `JList` with a `DefaultListModel`, `JTextField`, `JButton`, `JOptionPane` dialogs
- **java.time**: strict `dd-MM-uuuu` date parsing
- **java.nio.file**: saving and loading `tasks.txt`

## 🤝 Contributing

Contributions are welcome! Some ideas:

- sort the list by due date and highlight overdue tasks;
- one edit dialog with both fields instead of two prompts;
- save automatically on every change (and ask before closing with unsaved tasks);
- store `tasks.txt` in the user's home folder;
- delete with the **Delete** key and toggle with a double-click.

1. Fork the repository.
2. Create a branch: `git checkout -b feature/my-idea`.
3. Commit your changes: `git commit -m "Add my idea"`.
4. Push the branch and open a pull request.

## 📜 License

This project is open-source and available under the [MIT License](./LICENSE).

## 📬 Connect with Me

💬 I love meeting new people and discussing tech, business, and creative ideas. Let's connect! You can reach me on these platforms:

<div align="center">

[![Website](https://img.shields.io/badge/Website-4285F4?style=for-the-badge&logo=googlechrome&logoColor=white)](https://iqbolshoh.uz)
[![Gmail](https://img.shields.io/badge/Gmail-EA4335?style=for-the-badge&logo=gmail&logoColor=white)](mailto:iilhomjonov777@gmail.com)
[![GitHub](https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/iqbolshoh)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-0A66C2?style=for-the-badge&logo=linkedin&logoColor=white)](https://linkedin.com/in/iqbolshoh)
[![Telegram](https://img.shields.io/badge/Telegram-26A5E4?style=for-the-badge&logo=telegram&logoColor=white)](https://t.me/+998997799333)
[![WhatsApp](https://img.shields.io/badge/WhatsApp-25D366?style=for-the-badge&logo=whatsapp&logoColor=white)](https://wa.me/998997799333)
[![Instagram](https://img.shields.io/badge/Instagram-E4405F?style=for-the-badge&logo=instagram&logoColor=white)](https://instagram.com/iqbolshoh.dev)
[![X](https://img.shields.io/badge/X-000000?style=for-the-badge&logo=x&logoColor=white)](https://x.com/iqbolshoh_dev)
[![YouTube](https://img.shields.io/badge/YouTube-FF0000?style=for-the-badge&logo=youtube&logoColor=white)](https://www.youtube.com/@iqbolshoh_dev)

</div>
