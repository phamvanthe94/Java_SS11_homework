package SS11_ex05;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Event {
    // Field
    private String name;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    // Constructor

    public Event() {
    }

    public Event(String name, LocalDateTime startTime, LocalDateTime endTime) {
        this.name = name;
        this.startTime = startTime;
        this.endTime = endTime;
    }
    // Method

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    @Override
    public String toString() {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return "Tên sự kiện :" + name + "Thời gian bắt đầu :" + startTime.format(dtf) + "Thời gian kết thúc :" + endTime.format(dtf);
    }
}
