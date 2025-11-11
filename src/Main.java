//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Задача 1:
        int clientOS = 0;
        if (clientOS == 0) {
            System.out.println("Установите версию приложения для iOS по ссылке.");
        } else if (clientOS == 1) {
            System.out.println("Установите версию приложения для Android по ссылке.");
        } else {
            System.out.println("Неизвестная операционная система.");
        }
        // Задача 2
        String clientOSName = "iOS";
        int clientDeviceYear = 2015;

        switch (clientOSName) {
            case "iOS":
                if (clientDeviceYear < 2015) {
                    System.out.println("Установите облегченную версию приложения для iOS");
                } else {
                    System.out.println("Установите полную версию приложения для iOS");
                }
                break;
            case "Android":
                if (clientDeviceYear < 2015) {
                    System.out.println("Установите облегченную версию приложения для Android");
                } else {
                    System.out.println("Установите полную версию приложения для Android");
                }
                break;
            default:
                System.out.println("Неизвестная операционная система. Пожалуйста, проверьте совместимость устройства.");
        }



            // Задача 3:
            int year = 2021;

            if (year <= 1584) {
                System.out.println("Год должен быть больше 1584.");
            } else if ((year % 4 == 0 & year % 100 != 0) || (year % 400 == 0)) {
                System.out.println(year + " год является високосным.");
            } else {
                System.out.println(year + " год не является високосным.");
            }

            // Задача 4:
            int deliveryDistance = 95;
            int deliveryDays = 0;
            boolean possible = true;

            if (deliveryDistance <= 20) {
                deliveryDays = 1;
            } else if (deliveryDistance <= 60) {
                deliveryDays = 2;
            } else if (deliveryDistance <= 100) {
                deliveryDays = 3;
            } else {
                System.out.println("Доставка невозможна :(");
                possible = false;
            }

            if (possible) {
                System.out.println("Потребуется дней: " + deliveryDays);
            }

            // Задача 5:
            int monthNumber = 12;
            String season;

            switch (monthNumber) {
                case 1:
                case 2:
                case 12:
                    season = "зима";
                    break;
                case 3:
                case 4:
                case 5:
                    season = "весна";
                    break;
                case 6:
                case 7:
                case 8:
                    season = "лето";
                    break;
                case 9:
                case 10:
                case 11:
                    season = "осень";
                    break;
                default:
                    System.out.println("Номер месяца должен быть от 1 до 12.");
                    return;
            }

            System.out.println(monthNumber + "-й месяц принадлежит к сезону " + season + ".");
        }
    }

