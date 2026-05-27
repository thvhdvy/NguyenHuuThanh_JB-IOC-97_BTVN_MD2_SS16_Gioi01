package Gioi01_UngDungChatDonGian;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        List<Message> messages = new ArrayList<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        boolean flag = true;
        while (flag) {
            mainMenu();
            int n;
            while(true) {
                try
                {
                    n = Integer.parseInt(input.nextLine());
                    break;
                }
                catch (NumberFormatException e)
                {
                    System.out.print("Lua chon: ");
                }
            }
            switch (n) {
                case 1:
                    System.out.print("Nhap nguoi gui: ");
                    String sender = input.nextLine();
                    System.out.print("Nhap noi dung: ");
                    String content = input.nextLine();
                    LocalDateTime dateTime = LocalDateTime.now();
                    Message message = new Message(sender, content, dateTime);
                    messages.add(message);
                    break;
                case 2:
                    System.out.println("Lich su tro chuyen: ");
                    messages.forEach(System.out::println);
                    break;
                case 3:
                    System.out.println("Nhap nguoi gui: ");
                    String find_sender = input.nextLine();
                    System.out.println("Tin nhan cua " + find_sender + ": ");
                    messages.stream().filter(s -> s.getSender().equalsIgnoreCase(find_sender)).forEach(System.out::println);
                    break;
                case 4:
                    System.out.print("Nhap ngay: ");
                    LocalDate find_date;
                    while (true) {
                        try
                        {
                            find_date = LocalDate.parse(input.nextLine(), formatter);
                            break;
                        }
                        catch (DateTimeParseException e)
                        {
                            System.out.println("Ngay nhap vao khong hop le !");
                        }
                    }
                    System.out.println("Tin nhan trong ngay " + find_date + ": ");
                    LocalDate finalFind_date = find_date;
                    messages.stream()
                            .filter(s ->
                                    finalFind_date.format(formatter)
                                            .equals(
                                                    s.getTimestamp()
                                                            .format(formatter)
                                            )
                            )
                            .forEach(System.out::println);
                    break;
                case 0:
                    System.out.println("Thoat chuong trinh!");
                    flag = false;
                    break;
                default:
                    System.out.println("Lua chon khong hop le!");
                    break;
            }
        }

    }

    public static void mainMenu() {
        System.out.println("--- He thong quan ly tin nhan ---");
        System.out.println("1. Gui tin nhan");
        System.out.println("2. Xem lich su chat");
        System.out.println("3. Loc tin nhan theo nguoi gui");
        System.out.println("4. Loc tin nhan theo ngay");
        System.out.println("0. Thoat");
        System.out.print("Lua chon: ");
    }
}
