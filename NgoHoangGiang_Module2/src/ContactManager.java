import java.io.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.*;
import java.util.regex.Pattern;

public class ContactManager {
    private List<Contact> contacts = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    private final String FILE_PATH = "data/contacts.csv";

    public void showContacts() {
        if (contacts.isEmpty()) {
            System.out.println("Danh ba trong!");
            return;
        }
        int count = 0;
        for (Contact c : contacts) {
            System.out.println(c);
            count++;
            if (count % 5 == 0) {
                System.out.println("Nhan Enter de tiep tuc...");
                scanner.nextLine();
            }
        }
    }

    public void addContact() {
        try {
            System.out.print("So dien thoai: ");
            String phone = scanner.nextLine();
            if (!Pattern.matches("\\d{10,11}", phone)) {
                System.out.println("So diện thoai khong hop le!");
                return;
            }
            System.out.print("Nhom: ");
            String group = scanner.nextLine();
            System.out.print("Ho ten: ");
            String name = scanner.nextLine();
            System.out.print("Gioi tinh: ");
            String gender = scanner.nextLine();
            System.out.print("dia chi: ");
            String address = scanner.nextLine();
            System.out.print("Ngay sinh (YYYY-MM-DD): ");
            String birthdayStr = scanner.nextLine();
            LocalDate birthday = birthdayStr.isEmpty() ? null : LocalDate.parse(birthdayStr);
            System.out.print("Email: ");
            String email = scanner.nextLine();
            if (!email.isEmpty() && !Pattern.matches("^[\\w._%+-]+@[\\w.-]+\\.[a-zA-Z]{2,6}$", email)) {
                System.out.println("Email khong hop le!");
                return;
            }
            contacts.add(new Contact(phone, group, name, gender, address, birthday, email));
            System.out.println("Them danh ba thành công!");
        } catch (Exception e) {
            System.out.println("Loi nhap lieu: " + e.getMessage());
        }
    }

    public void updateContact() {
        System.out.print("Nhap so dien thoai can sua: ");
        String phone = scanner.nextLine();
        Optional<Contact> contactOpt = contacts.stream()
                .filter(c -> c.getPhoneNumber().equals(phone))
                .findFirst();
        if (!contactOpt.isPresent()) {
            System.out.println("Khong tim thay danh ba!");
            return;
        }
        Contact c = contactOpt.get();
        System.out.print("Nhom moi: ");
        String group = scanner.nextLine();
        if (!group.isEmpty()) c.setGroup(group);
        System.out.print("Ho ten moi: ");
        String name = scanner.nextLine();
        if (!name.isEmpty()) c.setFullName(name);
        System.out.print("Gioi tinh moi: ");
        String gender = scanner.nextLine();
        if (!gender.isEmpty()) c.setGender(gender);
        System.out.print("dia chi moi: ");
        String address = scanner.nextLine();
        if (!address.isEmpty()) c.setAddress(address);
        System.out.print("Ngay sinh moi (YYYY-MM-DD): ");
        String birthdayStr = scanner.nextLine();
        if (!birthdayStr.isEmpty()) c.setBirthday(LocalDate.parse(birthdayStr));
        System.out.print("Email moi: ");
        String email = scanner.nextLine();
        if (!email.isEmpty()) c.setEmail(email);
        System.out.println("Cap nhat danh ba thanh cong!");
    }

    public void deleteContact() {
        System.out.print("Nhap so dien thoai muon xoa: ");
        String phone = scanner.nextLine();
        Optional<Contact> contactOpt = contacts.stream()
                .filter(c -> c.getPhoneNumber().equals(phone))
                .findFirst();
        if (!contactOpt.isPresent()) {
            System.out.println("Khong tim thay danh ba!");
            return;
        }
        System.out.print("Ban co chac muon xoa? (Y/N): ");
        String confirm = scanner.nextLine();
        if (confirm.equalsIgnoreCase("Y")) {
            contacts.remove(contactOpt.get());
            System.out.println("Xoa thanh cong!");
        } else {
            System.out.println("Huy xoa!");
        }
    }

    public void searchContact() {
        System.out.print("Nhap so dien thoai hoac ho ten: ");
        String key = scanner.nextLine().toLowerCase();
        contacts.stream()
                .filter(c -> c.getPhoneNumber().contains(key) || c.getFullName().toLowerCase().contains(key))
                .forEach(System.out::println);
    }

    public void readFromFile() {
        System.out.print("Doc tu file se xoa bo nho hien tai. Tiep tuc? (Y/N): ");
        String confirm = scanner.nextLine();
        if (!confirm.equalsIgnoreCase("Y")) return;

        contacts.clear();
        try (BufferedReader br = Files.newBufferedReader(Paths.get(FILE_PATH))) {
            String line;
            br.readLine(); 
            while ((line = br.readLine()) != null) {
                String[] fields = line.split(",");
                LocalDate birthday = fields[5].isEmpty() ? null : LocalDate.parse(fields[5]);
                contacts.add(new Contact(fields[0], fields[1], fields[2], fields[3], fields[4], birthday, fields[6]));
            }
            System.out.println("Doc file thanh công!");
        } catch (IOException e) {
            System.out.println("Loi doc file: " + e.getMessage());
        }
    }

    public void writeToFile() {
        System.out.print("Ghi vao file se ghi de toan bo. Tiep tuc? (Y/N): ");
        String confirm = scanner.nextLine();
        if (!confirm.equalsIgnoreCase("Y")) return;

        try (BufferedWriter bw = Files.newBufferedWriter(Paths.get(FILE_PATH))) {
            bw.write("Phone,Group,FullName,Gender,Address,Birthday,Email\n");
            for (Contact c : contacts) {
                bw.write(c.toString() + "\n");
            }
            System.out.println("Ghi file thanh cong!");
        } catch (IOException e) {
            System.out.println("Loi ghi file: " + e.getMessage());
        }
    }
}