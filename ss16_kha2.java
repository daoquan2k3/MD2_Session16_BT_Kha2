package ss16;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class ss16_kha2 {
    public static class Event {
        private String name;
        private LocalDateTime startDate;
        private LocalDateTime endDate;

        public Event() {
        }

        public Event(String name, LocalDateTime startDate, LocalDateTime endDate) {
            this.name = name;
            this.startDate = startDate;
            this.endDate = endDate;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public LocalDateTime getStartDate() {
            return startDate;
        }

        public void setStartDate(LocalDateTime startDate) {
            this.startDate = startDate;
        }

        public LocalDateTime getEndDate() {
            return endDate;
        }

        public void setEndDate(LocalDateTime endDate) {
            this.endDate = endDate;
        }

        @Override
        public String toString() {
            return "Event{" +
                    "name='" + name + '\'' +
                    ", startDate=" + startDate +
                    ", endDate=" + endDate +
                    '}';
        }

        void inputData(Scanner sc) {
            System.out.println("Nhập tên sự kiện: ");
            this.name = sc.nextLine();
            this.startDate = inputStartDate(sc);
            this.endDate = inputEndDate(sc);
        }

        LocalDateTime inputStartDate(Scanner sc) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            while (true) {
                try {
                    System.out.println("Nhập thời gian bắt đầu(dd/MM/yyyy HH:mm): ");
                    String date = sc.nextLine();

                    return LocalDateTime.parse(date, formatter);
                } catch (DateTimeParseException e) {
                    System.err.println("Định dạnh không đúng vui lòng nhập lại!");
                }
            }
        }

        LocalDateTime inputEndDate(Scanner sc) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            while (true) {
                try {
                    System.out.println("Nhập thời gian kết thúc (dd/MM/yyyy HH:mm): ");
                    String date = sc.nextLine();
                    LocalDateTime endDate = LocalDateTime.parse(date, formatter);
                    if (endDate.isBefore(startDate)) {
                        System.err.println("Thời gian không đúng vui lòng nhập lại!");
                        continue;
                    }
                    return endDate;
                } catch (DateTimeParseException e) {
                    System.err.println("Định dạng không đúng vui lòng nhập lại!");
                }
            }
        }
    }

    static void main() {
        Scanner sc = new Scanner(System.in);
        Event e = new Event();
        while (true) {
            System.out.println("MENU");
            System.out.println("1. Thêm sự kiện");
            System.out.println("2. Hiển thị danh sách sự kiện");
            System.out.println("3. Thoát");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    e.inputData(sc);
                    break;
                case 2:
                    System.out.println(e.toString());
                    break;
                case 3:
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn không phù hợp!");
            }
        }
    }
}
