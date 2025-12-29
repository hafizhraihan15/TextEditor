import java.util.Stack;

class TextEditor {
    private String text;
    private Stack<String> undoStack;
    private Stack<String> redoStack;

    public TextEditor() {
        text = "";
        undoStack = new Stack<>();
        redoStack = new Stack<>();
    }

    // Menambah teks baru
    public void write(String newText) {
        undoStack.push(text);
        text += newText;
        redoStack.clear();
    }

    public void undo() {
        if (!undoStack.isEmpty()) {
            redoStack.push(text);
            text = undoStack.pop();
        } else {
            System.out.println("Tidak ada yang bisa di-undo!");
        }
    }
    public void redo() {
        if (!redoStack.isEmpty()) {
            undoStack.push(text);
            text = redoStack.pop();
        } else {
            System.out.println("Tidak ada yang bisa di-redo!");
        }
    }
    public void show() {
        System.out.println("Isi Text Editor:");
        System.out.println(text);
    }
}