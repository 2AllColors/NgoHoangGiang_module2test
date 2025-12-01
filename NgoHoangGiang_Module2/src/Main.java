import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            ContactManager manager = new ContactManager();
            while (true) {
                System.out.println("---- CHUONG TRINH QUAN LY DANH BA ----");
                System.out.println("1. Xem danh sach");
                System.out.println("2. Them moi");
                System.out.println("3. Cap nhat");
                System.out.println("4. Xoa");
                System.out.println("5. Tim kiem");
                System.out.println("6. Doc tu file");
                System.out.println("7. Ghi vao file");
                System.out.println("8. Thoat");
                System.out.print("Chon chuc nang: ");

                int choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1 -> manager.showContacts();
                    case 2 -> manager.addContact();
                    case 3 -> manager.updateContact();
                    case 4 -> manager.deleteContact();
                    case 5 -> manager.searchContact();
                    case 6 -> manager.readFromFile();
                    case 7 -> manager.writeToFile();
                    case 8 -> {
                        System.out.println("Thoat chuong trinh.");
                        return;
                    }
                    default -> System.out.println("Lua chon khong hop le!");
                }
            }
        } catch (NumberFormatException e) {

            e.printStackTrace();
        }
    }
}