package SS11_ex06;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
public class ChatApp {
   static List<Message> chatHistory = new ArrayList<>();
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        do {
            System.out.println("======= CHAT CONSOLE MENU =======");
            System.out.println("1.Gửi tin nhắn");
            System.out.println("2.Xem lịch sử chat");
            System.out.println("3.Lọc tin nhắn theo người gửi :");
            System.out.println("4.Lọc tin nhắn theo ngày ");
            System.out.println("5.Thoát");
            System.out.print("Chọn chức năng :");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    sendMessage(scanner);
                    break;
                case 2:
                    viewChatHistory();
                    break;
                case 3:
                    filteBySender(scanner);
                    break;
                case 4:
                    filteBydate(scanner);
                    break;
                case 5:
                    System.exit(0);
                    break;
                default:
                    System.err.println("Hãy chọn từ 1 - 5!");
            }
        } while (true);
    }

    private static void sendMessage(Scanner scanner) {
        System.out.println("Nhập tên người gửi : ");
        String sender = scanner.nextLine();
        System.out.println("Nhập nội dung :");
        String content = scanner.nextLine();

        Message message = new Message(sender, content, LocalDateTime.now());
        chatHistory.add(message);
        System.out.println("Tin nhắn đã được gửi !");
    }
    
    private static void viewChatHistory() {
        if (chatHistory.isEmpty()) {
            System.err.println("Chưa có tin nhắn !");
        } else {
            chatHistory.forEach(System.out::println);
        }
    }

    private static void filteBySender(Scanner scanner) {
        System.out.println("Nhập tên người gửi cần lọc :");
        String sender = scanner.nextLine();
        List<Message> filtered = chatHistory.stream()
                .filter(message -> message.getSender().equals(sender))
                .collect(Collectors.toList());
        if (filtered.isEmpty()) {
            System.err.println("Không tìm thấy tin nhắn nào của :" + sender);
        } else {
            filtered.forEach(System.out::println);
        }
    }

    private static void filteBydate(Scanner scanner) {
        System.out.println("Nhập ngày cần lọc (dd/MM/yyyy)");
        String dateStr =  scanner.nextLine();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        try {
            LocalDateTime date = LocalDateTime.parse(dateStr, formatter);
            List<Message> filtered = chatHistory.stream()
                    .filter(message -> message.getDate().equals(date))
                    .collect(Collectors.toList());

        }catch (DateTimeParseException e){
            System.err.println("Định dạng ngày không hợp lệ!");
        }catch (Exception e){
            System.err.println("Lỗi :" + e.getMessage());
        }
    }

}
