//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//Задача 1
        int a = 1000000;
        System.out.println("Значение переменной a с типом int равно " + a);

        byte b = -120;
        System.out.println("Значение переменной b с типом byte равно " + b);

        short c = 1000;
        System.out.println("Значение переменной c с типом short равно " + c);

        long d = 2000000000000L;
        System.out.println("Значение переменной d с типом long равно " + d);

        float e = 4.568F;
        System.out.println("Значение переменной e с типом float равно " + e);

        double f = 5.6835797;
        System.out.println("Значение переменной f с типом double равно " + f);

//Задача 2
        float g = 27.12F;
        System.out.println(g);

        long h = 987678965549L;
        System.out.println(h);

        float i = 2.786F;
        System.out.println(i);

        short j = 569;
        System.out.println(j);

        short k = -159;
        System.out.println(k);

        short l = 27897;
        System.out.println(l);

        byte m = 67;
        System.out.println(m);

//Задача 3
        byte studentsFirstClass = 23;
        byte studentsSecondClass = 27;
        byte studentsThirdClass = 30;
        int totalStudents = studentsFirstClass + studentsSecondClass + studentsThirdClass;
        short totalPapers = 480;
        int papersPerStudent = totalPapers/totalStudents;
        System.out.println("На каждого ученика расчитано " + papersPerStudent + " листов бумаги");

//Задача 4
        byte productivityInTwoMinutes = 16;
        int productivityInOneMinute = productivityInTwoMinutes/2;
        int productivityInTwentyMinutes = productivityInOneMinute * 20;
        System.out.println("За 20 минут машина произвела " + productivityInTwentyMinutes + " штук бутылок");
        short minutesIn24Hours = 24*60;
        int productivityIn24Hours = productivityInOneMinute * minutesIn24Hours;
        System.out.println("За сутки машина произвела " + productivityIn24Hours + " штук бутылок");
        int minutesIn3Days = 3 * minutesIn24Hours;
        int productivityIn3Days = productivityInOneMinute * minutesIn3Days;
        System.out.println("За 3 дня машина произвела " + productivityIn3Days + " штук бутылок");
        byte daysInOneMonth = 31;
        int minutesInOneMonth = daysInOneMonth * minutesIn24Hours;
        int productivityInOneMonth = productivityInOneMinute * minutesInOneMonth;
        System.out.println("За месяц машина произвела " + productivityInOneMonth + " штук бутылок");


//Задача 5
        byte totalCansOfPaintForSchool = 120;
        byte canOfWhitePaintForOneClassroom = 2;
        byte canOfBrownPaintForOneClassroom = 4;
        int totalCansForOneClass = canOfWhitePaintForOneClassroom + canOfBrownPaintForOneClassroom;
        int totalClassroomsInSchool = totalCansOfPaintForSchool/totalCansForOneClass;
        System.out.println("Всего в школе " + totalClassroomsInSchool + " классов");
        int totalCansOfWhitePaint = canOfWhitePaintForOneClassroom * totalClassroomsInSchool;
        int totalCansOfBrownPaint = canOfBrownPaintForOneClassroom * totalClassroomsInSchool;
        System.out.println("В школе, где " + totalClassroomsInSchool + " классов, нужно " + totalCansOfWhitePaint + " банок белой краски и " + totalCansOfBrownPaint + " банок коричневой краски");


//Задача 6
        byte bananas = 5;
        byte weightOfOneBanana = 80;
        int weightOfFiveBananas = bananas * weightOfOneBanana;
        short milkGr = 105 * 2;
        short icecream = 2;
        int icecreamWeight = icecream * 100;
        byte eggs = 4;
        byte weightOfOneEgg = 70;
        int weightOfFourEggs = eggs * weightOfOneEgg;

        int weightGr = weightOfFiveBananas + milkGr + icecreamWeight + weightOfFourEggs;
        System.out.println("Вес спортзавтрака " + weightGr + " грамм");

        int grPerKg = 1000;
        float weightKg = weightGr/(float)grPerKg;
        System.out.println("Вес спортзавтрака " + weightKg + " килограмм");

//Задача 7
        byte loseWeightKg = 7;
        short grPerKg1 = 1000;
        int loseWeightGr = loseWeightKg * grPerKg1;
        int daysIfLosing250Gr = loseWeightGr/250;
        int daysIfLosing500Gr = loseWeightGr/500;
        System.out.println("Если каждый день терять по 250 грамм, то потребуется " + daysIfLosing250Gr + " дней, а если терять по 500 грамм, то потребуется " + daysIfLosing500Gr + " дней");
        int averageDays = (daysIfLosing250Gr + daysIfLosing500Gr)/2;
        System.out.println("Среднее количество дней для потери веса составляет " + averageDays + " дней");

//Задача 8

        int mashasSalary = 67760;
        int denisSalary = 83690;
        int kristinasSalary = 76230;

        short salariesIncreasePercent = 10;

        float mashasSalaryAfterIncreasing = mashasSalary + mashasSalary/100f * salariesIncreasePercent;
        float differenceInAnnualMashasSalary = mashasSalaryAfterIncreasing * 12 - mashasSalary * 12;
        System.out.println("Маша теперь получает " + mashasSalaryAfterIncreasing + " рублей. Годовой доход вырос на " + differenceInAnnualMashasSalary + " рублей");

        float denisSalaryAfterIncreasing = denisSalary + denisSalary/100f * salariesIncreasePercent;
        float differenceInAnnualDenisSalary = denisSalaryAfterIncreasing * 12 - denisSalary * 12;
        System.out.println("Денис теперь получает " + denisSalaryAfterIncreasing + " рублей. Годовой доход вырос на " + differenceInAnnualDenisSalary + " рублей");

        float kristinasSalaryAfterIncreasing = kristinasSalary + kristinasSalary/100f * salariesIncreasePercent;
        float differenceInAnnualKristinasSalary = kristinasSalaryAfterIncreasing * 12 - kristinasSalary * 12;
        System.out.println("Кристина теперь получает " + kristinasSalaryAfterIncreasing + " рублей. Годовой доход вырос на " + differenceInAnnualKristinasSalary + " рублей");
    }
}