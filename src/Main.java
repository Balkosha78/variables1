 class Main {
    static void main(String[] args) {
        task1();
        task2();
        task3();
        task4();
        task5();
        task6();
        task7();
        task8();
    }

     static void task1() {
        System.out.println("Задача №1");
        int human;
        human = 17;
         if (human >=18) {
             System.out.println(" Если возраст человека равен " + human + " лет, то он совершеннолетний");
         }else
             System.out.println("Он не достиг совершеннолетия, нужно немного подождать");
         {
         }

        System.out.println("____________________________________________________________");
    }
     static void task2() {
        System.out.println("Задача №2");

       int temperature = -5 ;
       if (temperature >= 5) {
           System.out.println("На улице " + temperature + "  градусов, можно идти без шапки");
       }else
           System.out.println("На улице " + temperature + "  градусов, нужно надеть шапку");{
       }
        System.out.println("___________________________________________________________");
    }
     static void task3() {
        System.out.println("Задача №3");

        var dog = 8.0;
        dog = (dog + 4) - 3.5;
        var cat = 3.6;
        cat = (cat + 4) - 1.6;
        var paper = 763789;
        paper = (paper + 4) - 7639;

        System.out.println("dog = " + dog);
        System.out.println("cat = " + cat);
        System.out.println("paper = " + paper);
        System.out.println("___________________________________________________________");
    }
     static void task4() {
        System.out.println("Задача №4");

        var friend = 19;
        System.out.println("friend = " + friend);
        friend = friend + 2;
        System.out.println("friend = " + friend);
        friend = friend / 7;
        System.out.println("friend = " + friend);
        System.out.println("____________________________________________________________");
    }
     static void task5() {
        System.out.println("Задача №5");

        var frog = 3.5;
        System.out.println("frog = " + frog);
        frog = frog * 10;
        System.out.println("frog = " + frog);
        frog = frog / 3.5;
        System.out.println("frog = " + frog);
        frog = frog + 4;
        System.out.println("frog = " + frog);
        System.out.println("____________________________________________________________");
    }
     static void task6() {
        System.out.println("Задача №6");

        var boxerAlexWeight = 78.2;
        System.out.println("Вес боксера Алекса = " + boxerAlexWeight + " кг.");
        var boxerAntonWeight = 82.7;
        System.out.println("Вес боксера Антона = " + boxerAntonWeight + " кг.");
        var totalWeight = boxerAlexWeight + boxerAntonWeight;
        System.out.println("Общий вес двух бойцов = " + totalWeight);
        var weightDifference = Math.abs(boxerAlexWeight - boxerAntonWeight);
        System.out.println("Разница веса между бойцами = " + weightDifference);
        System.out.println("____________________________________________________________");
    }
     static void task7() {
        System.out.println("Задача №7");

        var boxerAlexWeight = 78.2;
        System.out.println("Вес боксера Алекса = " + boxerAlexWeight + " кг.");
        var boxerAntonWeight = 82.7;
        System.out.println("Вес боксера Антона = " + boxerAntonWeight + " кг.");
        var totalWeight = boxerAlexWeight + boxerAntonWeight;
        System.out.println("Общий вес двух бойцов = " + totalWeight);
        var weightDifference = boxerAntonWeight - boxerAlexWeight;
        System.out.println("Разница веса между бойцами 1 спосоюом= " + weightDifference);
        var weightDifference2 = boxerAntonWeight % boxerAlexWeight;
        System.out.println("Разница веса между бойцами 2 способом= " + weightDifference2);
        System.out.println("____________________________________________________________");
    }
     static void task8() {
        System.out.println("Задача №8");
        var totalWorkingHours = 640;
        var hoursPerEmployee = 8;
        var totalEmploees = totalWorkingHours / hoursPerEmployee;
        var totalWorkingHoursEmployees = (totalEmploees + 94) * hoursPerEmployee;
        System.out.println("Всего сотрудников компании = " + totalEmploees);
        System.out.println("Если в компании работает  " + totalEmploees + " человек, то всего " + totalWorkingHoursEmployees + " часов работы может быть поделено между сотрудниками");
        System.out.println("___________________________________________________________");
    }
}
