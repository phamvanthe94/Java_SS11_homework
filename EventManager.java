package SS11_ex05;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EventManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Event> events = new ArrayList<>();
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

       while (true) {
           try {
               System.out.println("Nhập tên sự kiện (hoặc nhập exit để thoát ))");
               String name = sc.nextLine();
               if(name.equalsIgnoreCase("exit")) {
                   break;
               }
               System.out.println("Nhập thời gian bắt đầu :");
               String starstr = sc.nextLine();
               LocalDateTime startdate = LocalDateTime.parse(starstr, dtf);

               System.out.println("Nhập thời gian kết thúc :");
               String endstr = sc.nextLine();
               LocalDateTime enddate = LocalDateTime.parse(endstr, dtf);
               if(enddate.isBefore(startdate)) {
                   System.err.println("lỗi! Thời gian kết thúc phải sau thời gian bắt đầu");
                   continue;
               }
               Event event = new Event(name, startdate, enddate);
               events.add(event);
               System.out.println("Sự kiện được thêm thành công !");
           }catch (DateTimeParseException e) {
               System.err.println("Sai định dạng ! Vui lòng nhập lại");
           }catch (Exception e) {
               System.err.println("lỗi : "+e.getMessage());
           }
           System.out.println("Danh sách sự kiện đã nhập :");
           for (Event event : events) {
               System.out.println("-------------------------");
               System.out.println(event);
           }
       }
    }
}
