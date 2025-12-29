import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        TextEditor editor = new TextEditor();

        while (true) {
            System.out.println("\n=== MENU TEXT EDITOR ===");
            System.out.println("1. Write");
            System.out.println("2. Undo");
            System.out.println("3. Redo");
            System.out.println("4. Show");
            System.out.println("5. Exit");
            System.out.print("Pilih : ");

            int pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {
                case 1:
                    System.out.print("Masukkan teks: ");
                    String text = input.nextLine();
                    editor.write(text);
                    break;

                case 2:
                    editor.undo();
                    break;

                case 3:
                    editor.redo();
                    break;

                case 4:
                    editor.show();
                    break;

                case 5:
                    System.out.println("Program selesai.");
                    return;

                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
    }
}