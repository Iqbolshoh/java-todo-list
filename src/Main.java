import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.ArrayList;
import java.util.List;

public class Main {
    // Due dates are always entered and shown as dd-mm-yyyy
    static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd-MM-uuuu").withResolverStyle(ResolverStyle.STRICT);

    // Tasks are saved in the folder the app is started from
    static final Path SAVE_FILE = Paths.get("tasks.txt");

    private final DefaultListModel<TaskItem> listModel = new DefaultListModel<>();
    private final JList<TaskItem> taskList = new JList<>(listModel);
    private final JTextField taskField = new JTextField();
    private final JTextField dateField = new JTextField();
    private final JPanel content;

    public Main() {
        content = buildContent();
        loadTasks();
    }

    // Builds the whole UI inside one panel, so it can be shown in a window (or rendered offscreen)
    private JPanel buildContent() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Task list
        taskList.setCellRenderer(new CustomListRenderer());
        taskList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        panel.add(new JScrollPane(taskList), BorderLayout.CENTER);

        // Input panel (task text and due date)
        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        inputPanel.add(new JLabel("Task:"));
        inputPanel.add(taskField);
        inputPanel.add(new JLabel("Due Date (dd-mm-yyyy):"));
        inputPanel.add(dateField);

        // Buttons panel
        JPanel buttonPanel = new JPanel(new GridLayout(1, 5, 10, 10));
        JButton addButton = new JButton("Add");
        JButton removeButton = new JButton("Remove");
        JButton editButton = new JButton("Edit");
        JButton saveButton = new JButton("Save");
        JButton toggleButton = new JButton("Completed");

        // Narrow side margins, so "Completed" is not cut to "Comple..." in a 600 px window
        for (JButton button : new JButton[]{addButton, removeButton, editButton, saveButton, toggleButton}) {
            button.setMargin(new Insets(4, 4, 4, 4));
            buttonPanel.add(button);
        }

        addButton.addActionListener(e -> addTask());
        removeButton.addActionListener(e -> removeTask());
        editButton.addActionListener(e -> editTask());
        saveButton.addActionListener(e -> saveTasks());
        toggleButton.addActionListener(e -> toggleTaskStatus());

        // Pressing Enter in either field adds the task
        taskField.addActionListener(e -> addTask());
        dateField.addActionListener(e -> addTask());

        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        return panel;
    }

    private void showWindow() {
        JFrame frame = new JFrame("To-Do List");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 500);
        frame.add(content);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    static boolean isValidDate(String text) {
        try {
            LocalDate.parse(text, DATE_FORMAT);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    // Add a new task
    private void addTask() {
        String taskText = taskField.getText().trim();
        String dueDateText = dateField.getText().trim();
        if (taskText.isEmpty() || dueDateText.isEmpty()) {
            return;
        }
        if (!isValidDate(dueDateText)) {
            showMessage("Please enter the due date as dd-mm-yyyy, e.g. 31-12-2026.");
            return;
        }
        listModel.addElement(new TaskItem(taskText, dueDateText));
        taskField.setText("");
        dateField.setText("");
        taskField.requestFocusInWindow();
    }

    // Remove the selected task
    private void removeTask() {
        int selectedIndex = taskList.getSelectedIndex();
        if (selectedIndex != -1) {
            listModel.remove(selectedIndex);
        }
    }

    // Edit the selected task (the dialogs start with the current values)
    private void editTask() {
        int selectedIndex = taskList.getSelectedIndex();
        if (selectedIndex == -1) {
            return;
        }
        TaskItem item = listModel.getElementAt(selectedIndex);
        String newTaskText = JOptionPane.showInputDialog(content, "Enter new task:", item.getTask());
        if (newTaskText == null || newTaskText.trim().isEmpty()) {
            return;
        }
        String newDueDateText = JOptionPane.showInputDialog(content, "Enter new due date (dd-mm-yyyy):", item.getDueDate());
        if (newDueDateText == null) {
            return;
        }
        newDueDateText = newDueDateText.trim();
        if (!isValidDate(newDueDateText)) {
            showMessage("Please enter the due date as dd-mm-yyyy, e.g. 31-12-2026.");
            return;
        }
        item.setTask(newTaskText.trim());
        item.setDueDate(newDueDateText);
        taskList.repaint();
    }

    // Toggle the completed status of the selected task
    private void toggleTaskStatus() {
        int selectedIndex = taskList.getSelectedIndex();
        if (selectedIndex != -1) {
            listModel.getElementAt(selectedIndex).toggleCompleted();
            taskList.repaint();
        }
    }

    // Save all tasks to tasks.txt (one task per line: completed flag, due date, text; tab-separated)
    private void saveTasks() {
        List<String> lines = new ArrayList<>();
        for (int i = 0; i < listModel.size(); i++) {
            lines.add(listModel.getElementAt(i).toLine());
        }
        try {
            Files.write(SAVE_FILE, lines, StandardCharsets.UTF_8);
            showMessage(listModel.size() + " task(s) saved to " + SAVE_FILE.toAbsolutePath());
        } catch (IOException e) {
            showMessage("Could not save tasks: " + e.getMessage());
        }
    }

    // Load the tasks saved earlier, if tasks.txt exists
    private void loadTasks() {
        if (!Files.exists(SAVE_FILE)) {
            return;
        }
        try {
            for (String line : Files.readAllLines(SAVE_FILE, StandardCharsets.UTF_8)) {
                TaskItem item = TaskItem.fromLine(line);
                if (item != null) {
                    listModel.addElement(item);
                }
            }
        } catch (IOException e) {
            System.err.println("Could not load tasks: " + e.getMessage());
        }
    }

    private void showMessage(String message) {
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println(message);
        } else {
            JOptionPane.showMessageDialog(content, message);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().showWindow());
    }
}

// Task class
class TaskItem {
    private String task;
    private String dueDate;
    private boolean isCompleted;

    public TaskItem(String task, String dueDate) {
        this.task = task;
        this.dueDate = dueDate;
        this.isCompleted = false;
    }

    public void toggleCompleted() {
        isCompleted = !isCompleted;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public String getTask() {
        return task;
    }

    public void setTask(String task) {
        this.task = task;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    String toLine() {
        return (isCompleted ? "1" : "0") + "\t" + dueDate + "\t" + task.replace('\t', ' ');
    }

    static TaskItem fromLine(String line) {
        String[] parts = line.split("\t", 3);
        if (parts.length < 3 || parts[2].isEmpty()) {
            return null;
        }
        TaskItem item = new TaskItem(parts[2], parts[1]);
        item.isCompleted = "1".equals(parts[0]);
        return item;
    }

    @Override
    public String toString() {
        return (isCompleted ? "✓ " : "✗ ") + task + " (" + dueDate + ")";
    }
}

// Custom list renderer: completed tasks are green, open ones dark red
class CustomListRenderer extends DefaultListCellRenderer {
    private static final long serialVersionUID = 1L;
    private static final Color DONE = new Color(0x2E7D32);
    private static final Color OPEN = new Color(0xB71C1C);

    @Override
    public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
        JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
        label.setBorder(BorderFactory.createEmptyBorder(4, 6, 4, 6));
        if (value instanceof TaskItem && !isSelected) {
            label.setForeground(((TaskItem) value).isCompleted() ? DONE : OPEN);
        }
        return label;
    }
}
