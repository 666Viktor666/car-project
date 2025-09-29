public class Main {
    public static void main(String[] args) {
        System.out.println("=== Практическое задание: Класс Car ===\n");

        // Создаём несколько экземпляров класса Car
        Car car1 = new Car("Toyota Camry", 2020);
        Car car2 = new Car("BMW X5", 2022);
        Car car3 = new Car("Lada Vesta", 2019);

        // Выводим информацию о машинах
        car1.displayInfo();
        car2.displayInfo();
        car3.displayInfo();

        System.out.println("\n=== Сигналы машин ===");
        // Вызываем метод makeBeBe для каждой машины
        car1.makeBeBe();
        car2.makeBeBe();
        car3.makeBeBe();

        System.out.println("\n=== Переопределяем переменные ===");
        // Переопределяем поля
        car1.model = "Tesla Model S";
        car1.year = 2023;

        car2.model = "Audi Q7";
        car2.year = 2021;

        // Проверяем изменения
        car1.displayInfo();
        car2.displayInfo();

        // Снова сигналы
        car1.makeBeBe();
        car2.makeBeBe();
    }
}