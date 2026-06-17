
public class Main {
    public static void main(String[] args) {

        System.out.println("Домашняя работа 7");

        System.out.println("Задача 1");

        int firstFriday = 3;
        int step = 7;
        for (int i = firstFriday; i < 32; i++) {
            if ((i - firstFriday) % step != 0) {
                continue;
            }
            System.out.println("Сегодня пятница, " + i + "-е число");
        }


        System.out.println("Задача 2");

        int traveledDistance = 0;
        int stepForMessage = 500;
        int totalDistance = 42195;
        int numberOfMessages = 0;
        do {
            System.out.println("Держитесь! Осталось " + (totalDistance - traveledDistance) + " метров");
            traveledDistance += stepForMessage;
            numberOfMessages += 1;
        }
        while (traveledDistance <= totalDistance);
        System.out.println("Количество сообщений " + numberOfMessages);

        System.out.println("Второй вариант решения");

        traveledDistance = 0;
        numberOfMessages = 0;
        for (; traveledDistance <= totalDistance; traveledDistance += stepForMessage) {
            System.out.println("Держитесь! Осталось " + (totalDistance - traveledDistance) + " метров");
            numberOfMessages += 1;
        }
        System.out.println("Количество сообщений " + numberOfMessages);


        System.out.println("Задача 3");


        int budget = 540;
        int parkingDays = 0;
        int koeff = 5;
        int priceFoDay = 100;


        for (; budget >= priceFoDay; ) {


            parkingDays++;


            if ((parkingDays % koeff == 0) && (parkingDays != 0)) {

            } else {
                budget -= priceFoDay;
            }


        }
        System.out.println("Текущий бюджет позволит оплатить " + parkingDays + " дней парковки");


        System.out.println("Второй вариант задачи 3");

        budget = 1750;
        parkingDays = 0;


        while (budget >= priceFoDay) {


            parkingDays++;

            if ((parkingDays % koeff == 0) && (parkingDays != 0)) {
                continue;
            }
            budget -= priceFoDay;

        }
        System.out.println("Текущий бюджет позволит оплатить " + parkingDays + " дней парковки");


        System.out.println("Задача 4");


        int month = 0;
        float total = 0;
        float monthDep = 15000;
        int savingKoeff = 6;
        float bankKoeff = 1.07f;

        while (true) {

            month++;
            if (month % savingKoeff == 0) {
                total = (total + monthDep) * bankKoeff;
            } else {
                total = total + monthDep;
            }
            System.out.println("Месяц " + month + " сумма накоплений составляет " + String.format("%.2f", total));

            if (total >= 12_000_000) {
                break;
            }

        }
        System.out.println("На " + month + " месяц сумма накоплений достигла " + String.format("%.2f", total));


        System.out.println("Задача 5");

        int charge = 20;
        int minute = 0;
        int overheats = 0;

        while (charge < 100 && overheats <= 3) {
            minute++;

            if (overheats == 3) {
                break;
            }

            if (minute % 10 == 0) {
                overheats++;
                System.out.println("Зарядка прекращена. Текущий заряд: " + charge + "%");
                minute++;
                continue;
            }
            charge += 2;

            System.out.println("минута " + minute + " заряд " + charge + "%");


        }
        System.out.println("Зарядка досрочно завершена. Заряд: " + charge + " Время зарядки составило: " + minute + "минут");


    }
}