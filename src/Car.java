public class Car {
    // Поля класса
    public String model;
    public int year;

    // Конструктор
    public Car(String model, int year) {
        this.model = model;
        this.year = year;
    }

    // Метод makeBeBe
    public void makeBeBe() {
        System.out.println("Машина " + model + " (" + year + "):");

        if (year >= 2022) {
            System.out.println("   🔦 Фары моргнули");
            System.out.println("   🎵 Прозвучал: Мелодичный БИП-БИП!");
            System.out.println("   🔒 Двери автоматически закрылись");
        } else if (year >= 2015) {
            System.out.println("   🔊 Прозвучал: Громкий БИИИП!");
            System.out.println("   💡 Габариты мигнули");
        } else {
            System.out.println("   📢 Прозвучал: Хриплый БИ-БИП!");
            System.out.println("   ⚠️  Замигал аварийный сигнал");
        }
        System.out.println(); // пустая строка для красоты
    }

    // Дополнительный метод для информации
    public void displayInfo() {
        System.out.println("Модель: " + model + ", Год: " + year);
    }
}
